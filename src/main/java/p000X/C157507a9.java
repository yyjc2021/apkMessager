package p000X;

import java.io.InputStream;
import java.util.Scanner;

/* renamed from: X.7a9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C157507a9 {
    public static String A00() {
        InputStream resourceAsStream = null;
        try {
            try {
                resourceAsStream = C157507a9.class.getResourceAsStream("/assets/params_map.txt");
                Scanner scannerUseDelimiter = new Scanner(resourceAsStream).useDelimiter("\\A");
                return scannerUseDelimiter.hasNext() ? scannerUseDelimiter.next() : "";
            } catch (Exception e) {
                throw C18N.A0r("IOException encountered while reading resource", e);
            }
        } finally {
            AbstractC27591Ad.A01(resourceAsStream);
        }
    }
}
