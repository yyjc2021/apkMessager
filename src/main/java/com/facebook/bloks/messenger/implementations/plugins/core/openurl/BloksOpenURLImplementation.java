package com.facebook.bloks.messenger.implementations.plugins.core.openurl;

import android.content.Context;
import android.net.Uri;
import java.util.Set;
import p000X.AbstractC44953LDy;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass000;
import p000X.AnonymousClass016;
import p000X.C03b;
import p000X.C0C4;
import p000X.C118825ig;
import p000X.C34580Gbr;
import p000X.C36196HIy;
import p000X.C36197HIz;
import p000X.C36624HaZ;
import p000X.C36687Hba;
import p000X.C41737Jmi;
import p000X.C44871L9k;
import p000X.ECG;
import p000X.HJ0;
import p000X.HJ1;
import p000X.HJ2;
import p000X.HJ3;
import p000X.HJ4;
import p000X.L72;

/* loaded from: classes7.dex */
public final class BloksOpenURLImplementation {
    public static final Set A00 = ECG.A18(new String[]{"fb", "instagram", "http", "whatsapp", "tel", "mailto"});

    /* JADX WARN: Removed duplicated region for block: B:84:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(C36624HaZ c36624HaZ, C44871L9k c44871L9k) {
        String string;
        boolean z;
        String strA00;
        C118825ig c118825igA02 = AbstractC44953LDy.A02(c36624HaZ);
        Context context = AbstractC44953LDy.A01(c36624HaZ).A00;
        C03b c03bA01 = AnonymousClass016.A01(HJ2.A00);
        C03b c03bA012 = AnonymousClass016.A01(HJ3.A00);
        C03b c03bA013 = AnonymousClass016.A01(C36196HIy.A00);
        C03b c03bA014 = AnonymousClass016.A01(C36197HIz.A00);
        C03b c03bA015 = AnonymousClass016.A01(HJ4.A00);
        C03b c03bA016 = AnonymousClass016.A01(HJ1.A00);
        C03b c03bA017 = AnonymousClass016.A01(new L72(context, 19));
        C03b c03bA018 = AnonymousClass016.A01(HJ0.A00);
        C03b c03bA019 = AnonymousClass016.A01(new L72(context, 20));
        Object obj = c44871L9k.A00.get(0);
        if (obj != null && (string = obj.toString()) != null && string.length() != 0) {
            try {
                Uri uriA04 = C0C4.A04(string);
                if (uriA04 != null) {
                    C34580Gbr c34580Gbr = new C34580Gbr(uriA04, c36624HaZ, string, c03bA013, c03bA012, c03bA017, c03bA014, c03bA015, c03bA01, c03bA016, c03bA019, c03bA018);
                    C36687Hba c36687Hba = C36687Hba.A03;
                    String host = AbstractC93734aB.A0F(string).getHost();
                    if (host == null) {
                        z = false;
                    } else {
                        int iHashCode = host.hashCode();
                        if (iHashCode == -1133768866) {
                            strA00 = AnonymousClass000.A00(117);
                        } else if (iHashCode == 93832589) {
                            strA00 = "bloks";
                        } else if (iHashCode == 1308232871 && host.equals(AnonymousClass000.A00(209))) {
                            z = true;
                        }
                        if (!host.equals(strA00)) {
                        }
                    }
                    c36687Hba.A04(context, new C41737Jmi(!z, true), c34580Gbr, c118825igA02);
                    return null;
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        return null;
    }
}
