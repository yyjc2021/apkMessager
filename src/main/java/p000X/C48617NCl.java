package p000X;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;

/* renamed from: X.NCl, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48617NCl {
    public final CopyOnWriteArrayList A00 = new CopyOnWriteArrayList();
    public static final Pattern A06 = Pattern.compile("^\\$([A-Z]+).*$");
    public static final Pattern A05 = Pattern.compile(".*GSV$");
    public static final Pattern A02 = Pattern.compile("((?:[^,\\r\\n]*){1})$");
    public static final Pattern A09 = Pattern.compile("[^,]+(?=[*][^*]*$)");
    public static final Pattern A04 = Pattern.compile("^([^,]*,){3,4}");
    public static final Pattern A07 = Pattern.compile("(([-0-9]*([.][0-9]*)?)*,){3,4}");
    public static final Pattern A0A = Pattern.compile("(?:[^,]*,){0}([^,]*)");
    public static final Pattern A03 = Pattern.compile("(?:[^,]*,){1}([^,]*)");
    public static final Pattern A01 = Pattern.compile("(?:[^,]*,){2}([^,]*)");
    public static final Pattern A08 = Pattern.compile("(?:[^,]*,){3}([^,]*)");
}
