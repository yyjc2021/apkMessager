package p000X;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.SortedMap;
import java.util.TreeMap;

/* renamed from: X.QDq, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53358QDq {

    @Deprecated
    public static final Charset A00;

    @Deprecated
    public static final Charset A01;

    @Deprecated
    public static final Charset A02;

    @Deprecated
    public static final Charset A03;

    @Deprecated
    public static final Charset A04;

    @Deprecated
    public static final Charset A05;
    public static final SortedMap A06;

    static {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        Charset charset = StandardCharsets.ISO_8859_1;
        treeMap.put(charset.name(), charset);
        Charset charset2 = StandardCharsets.US_ASCII;
        treeMap.put(charset2.name(), charset2);
        Charset charset3 = StandardCharsets.UTF_16;
        treeMap.put(charset3.name(), charset3);
        Charset charset4 = StandardCharsets.UTF_16BE;
        treeMap.put(charset4.name(), charset4);
        Charset charset5 = StandardCharsets.UTF_16LE;
        treeMap.put(charset5.name(), charset5);
        Charset charset6 = StandardCharsets.UTF_8;
        treeMap.put(charset6.name(), charset6);
        A06 = Collections.unmodifiableSortedMap(treeMap);
        A00 = StandardCharsets.ISO_8859_1;
        A01 = StandardCharsets.US_ASCII;
        A02 = StandardCharsets.UTF_16;
        A03 = charset4;
        A04 = charset5;
        A05 = charset6;
    }
}
