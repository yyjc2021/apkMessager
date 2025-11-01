package com.google.common.base;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.logging.Level;
import java.util.logging.Logger;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44809L6o;
import p000X.AnonymousClass001;
import p000X.C0RU;

/* loaded from: classes4.dex */
public final class Strings {
    public static String lenientFormat(String template, Object... args) {
        int length;
        String strValueOf = String.valueOf(template);
        int i = 0;
        int i2 = 0;
        while (true) {
            length = args.length;
            if (i2 >= length) {
                break;
            }
            Object objA12 = args[i2];
            if (objA12 == null) {
                objA12 = StrictModeDI.empty;
            } else {
                try {
                    objA12 = objA12.toString();
                } catch (Exception e) {
                    String strA0b = AbstractC10760Rg.A0b(AnonymousClass001.A0Y(objA12), Integer.toHexString(System.identityHashCode(objA12)), '@');
                    Logger.getLogger(AbstractC44809L6o.A00(371)).log(Level.WARNING, AbstractC10760Rg.A0Z(AbstractC44809L6o.A00(228), strA0b), (Throwable) e);
                    objA12 = AbstractC10760Rg.A12("<", strA0b, AbstractC44809L6o.A00(75), AnonymousClass001.A0Y(e), ">");
                }
            }
            args[i2] = objA12;
            i2++;
        }
        int length2 = strValueOf.length();
        StringBuilder sbA0l = AnonymousClass001.A0l((length * 16) + length2);
        int i3 = 0;
        while (i < length) {
            int iIndexOf = strValueOf.indexOf("%s", i3);
            if (iIndexOf == -1) {
                break;
            }
            sbA0l.append((CharSequence) strValueOf, i3, iIndexOf);
            sbA0l.append(args[i]);
            i3 = iIndexOf + 2;
            i++;
        }
        sbA0l.append((CharSequence) strValueOf, i3, length2);
        if (i < length) {
            sbA0l.append(" [");
            sbA0l.append(args[i]);
            for (int i4 = i + 1; i4 < length; i4++) {
                AnonymousClass001.A1G(sbA0l);
                sbA0l.append(args[i4]);
            }
            sbA0l.append(']');
        }
        return sbA0l.toString();
    }

    public static String repeat(String string, int count) {
        if (count <= 1) {
            boolean z = count >= 0;
            if (z) {
                return count == 0 ? "" : string;
            }
            Preconditions.checkArgument(z, "invalid count: %s", count);
            throw C0RU.createAndThrow();
        }
        int length = string.length();
        long j = length * count;
        int i = (int) j;
        if (i != j) {
            throw new ArrayIndexOutOfBoundsException(AbstractC10760Rg.A0W("Required array size too large: ", j));
        }
        char[] cArr = new char[i];
        string.getChars(0, length, cArr, 0);
        while (true) {
            int i2 = i - length;
            if (length >= i2) {
                System.arraycopy(cArr, 0, cArr, length, i2);
                return new String(cArr);
            }
            System.arraycopy(cArr, 0, cArr, length, length);
            length <<= 1;
        }
    }
}
