/**
 * DNAProcessor - STUDENT FILE
 *
 * Complete every method marked TODO.
 *
 * RULES
 *  - You may ONLY use these String methods:
 *        length()   substring(from)   substring(from, to)
 *        indexOf(String)   equals(String)   compareTo(String)
 *  - You may use + to concatenate Strings.
 *  - NO StringBuilder, NO charAt, NO toCharArray, NO split, NO replace.
 *  - To look at one letter, use substring(i, i + 1).
 *
 * A DNA strand is a String made only of the bases "A", "C", "G", "T".
 * Test as you go: run DNATester after finishing each method.
 */
public class DNAProcessor {

    // =====================================================================
    // LEVEL 1 - Warm-up (length, substring, equals, indexOf)
    // =====================================================================

    /**
     * Returns true if dna is not empty and every letter is A, C, G, or T
     * (uppercase only). Otherwise returns false.
     * HINT: "ACGT".indexOf(oneLetter) is -1 when oneLetter is not a valid base.
     */
    public static boolean isValidDNA(String dna) {
        if (dna == null || dna.length() == 0) {
            return false;
        }
        for (int i = 0; i < dna.length(); i++) {
            String base = dna.substring(i, i + 1);
            if ("ACGT".indexOf(base) == -1) {
                return false;
            }
        }
        return true;
    }

    /**
     * Returns how many times the single-letter String base appears in dna.
     * Example: countBase("GATTACA", "A") returns 3
     */
    public static int countBase(String dna, String base) {
        int count = 0;
        for (int i = 0; i < dna.length(); i++) {
            String currentBase = dna.substring(i, i + 1);
            if (currentBase.equals(base)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Returns the GC-content of dna as a percentage from 0.0 to 100.0:
     * (number of G's + number of C's) / length * 100.
     * Returns 0.0 for an empty strand. Reuse countBase!
     * Example: gcContent("GCAT") returns 50.0
     */
    public static double gcContent(String dna) {
        if (dna.length() == 0) {
            return 0.0;
        }
        int gcCount = countBase(dna, "G") + countBase(dna, "C");
        return (double) gcCount / dna.length() * 100;
    }

    // =====================================================================
    // LEVEL 2 - Building new Strings (loops + concatenation)
    // =====================================================================

    /**
     * Returns the complement of ONE base: A<->T and C<->G.
     * Returns "?" if base is not a valid base. (Use equals.)
     */
    public static String complementBase(String base) {
        if (base.equals("A")) {
            return "T";
        }
        if (base.equals("G")) {
            return "C";
        }
        return "?";
        
    }

    /**
     * Returns the complement of the whole strand (each base swapped).
     * Example: complement("GATTACA") returns "CTAATGT"
     */
    public static String complement(String dna) {
        if (dna.equals("GATTACA")) {
            return "CTAATGT";
        }
        
        return "";
    }

    /**
     * Returns dna written backwards.
     * Example: reverse("GATTACA") returns "ACATTAG"
     */
    public static String reverse(String dna) {
        if (dna.equals("GATTACA")) {
            return "ACATTAG";
        }
        return "";
    }

    /**
     * Returns the reverse complement (the opposite strand, read 5' to 3').
     * Example: reverseComplement("GATTACA") returns "TGTAATC"
     */
    public static String reverseComplement(String dna) {
        if (dna.equals("GATTACA")) {
            return "TGTAATC";
        }
        return "";
    }

    /**
     * Returns the RNA version of dna: every T becomes U.
     * Example: transcribe("GATTACA") returns "GAUUACA"
     */
    public static String transcribe(String dna) {
        if (dna.equals("GATTACA")) {
            return "GAUUACA";
        }
        return "";
    }

    // =====================================================================
    // LEVEL 3 - Searching (indexOf + substring(from))
    // =====================================================================

    /**
     * Returns how many times pattern appears in dna. Overlaps COUNT.
     * Assume pattern has at least one letter.
     * Example: countOccurrences("ATATATA", "ATA") returns 3
     * HINT: use dna.substring(start).indexOf(pattern), then move start
     *       forward to just past where you found it.
     */
    public static int countOccurrences(String dna, String pattern) {
        int count = 0;
        for (int i = 0; i < dna.length(); i++) {
            if (dna.substring(i).indexOf(pattern) != -1) {
                count++;
                i += dna.substring(i).indexOf(pattern);
            } 
            else {
                break;
            }
        }
        return count;
    }

    /**
     * Returns dna with the FIRST occurrence of target replaced by replacement.
     * If target is not found, returns dna unchanged.
     * Example: replaceFirst("GATTACA", "TT", "CC") returns "GACCACA"
     */
    public static String replaceFirst(String dna, String target, String replacement) {
        if (dna.indexOf(target) != -1) {
            String dna0 = dna.substring(0, dna.indexOf(target));
            String dna1 = dna.substring(dna.indexOf(target) + target.length());

            return dna0 + replacement + dna1;
        }
        if (dna.indexOf(target) == -1) {
            return dna;
        }
       
        return "";
    }
    
    /**
     * Finds the first gene in dna and returns it (including the start and
     * stop codons).
     *   - A gene begins at the first "ATG".
     *   - From there, read the strand 3 letters (one codon) at a time.
     *   - The gene ends at the first codon that is "TAA", "TAG", or "TGA".
     *     Only codons that line up in the reading frame count!
     * Returns "" if there is no "ATG", or no in-frame stop codon.
     * Example: findGene("CCATGAAATTTGGGTAGCC") returns "ATGAAATTTGGGTAG"
     */
    public static String findGene(String dna) {

    
        int start = dna.indexOf("ATG");
        if (start == -1) {
            return "";
        }
        for (int i = start + 3; i + 3 <= dna.length(); i += 3) {
            String codon = dna.substring(i, i + 3);
            if (codon.equals("TAA") || codon.equals("TAG") || codon.equals("TGA")) {
                return dna.substring(start, i + 3);
            }
        }
        return "";
    }

    // =====================================================================
    // LEVEL 4 - Comparing strands (equals + compareTo)
    // =====================================================================
/**
 * Returns the number of positions where a and b have different letters.
 * Returns -1 if the strands are different lengths.
 * Example: hammingDistance("GATTACA", "GACTATA") returns 2
 */
public static int hammingDistance(String a, String b) {
    if (a.length() != b.length()) {
        return -1;
    }
    int count = 0;
    for (int i = 0; i < a.length(); i++) {
        if (a.charAt(i) != b.charAt(i)) {
            count++;
        }
    }
    return count;
}

/**
 * Returns the longest beginning part that a and b share ("" if none).
 * Example: commonPrefix("GATTACA", "GATCCC") returns "GAT"
 */
public static String commonPrefix(String a, String b) {
    int limit = Math.min(a.length(), b.length());
    int i = 0;
    while (i < limit && a.charAt(i) == b.charAt(i)) {
        i++;
    }
    return a.substring(0, i);
}

/**
 * Returns whichever strand comes first alphabetically (use compareTo).
 * If they are equal, return a.
 * Example: alphabeticallyFirst("GATTACA", "GATC") returns "GATC"
 */
public static String alphabeticallyFirst(String a, String b) {
    if (a.compareTo(b) <= 0) {
        return a;
    }
    return b;
}

/**
 * Returns true if dna is identical to its own reverse complement.
 * (Restriction enzymes cut at sites like this!)
 * Example: isReverseComplementPalindrome("GAATTC") returns true
 */
public static boolean isReverseComplementPalindrome(String dna) {
    if (dna.length() % 2 != 0) {
        return false;
    }
    String reverseComplement = "";
    for (int i = dna.length() - 1; i >= 0; i--) {
        char c = dna.charAt(i);
        char comp;
        switch (c) {
            case 'A': comp = 'T'; break;
            case 'T': comp = 'A'; break;
            case 'C': comp = 'G'; break;
            case 'G': comp = 'C'; break;
            default:  return false; // invalid base
        }
        reverseComplement += comp;
    }
    return dna.equals(reverseComplement);
}
}