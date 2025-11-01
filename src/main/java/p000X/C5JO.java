package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.storage.cask.fbapps.FBCask;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: X.5JO */
/* loaded from: classes4.dex */
public final class C5JO {
    public final C273418w A00 = C273518x.A00(131131);

    public static final File A00(FbUserSession fbUserSession, C5JO c5jo) {
        File fileA01 = ((FBCask) C273418w.A0D(c5jo.A00)).A01(fbUserSession, 1414289738);
        if (fileA01.exists() || fileA01.mkdirs()) {
            return fileA01;
        }
        throw new C160137ez(AbstractC10760Rg.A0x("Unable to create ", fileA01.getName(), " directory under ", fileA01.getParent()));
    }

    public final QQ1 A01(FbUserSession fbUserSession, String str, String str2, int i) {
        Optional optionalM407of;
        C24750yX.A0G(str, 3);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        File[] fileArrListFiles = A00(fbUserSession, this).listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                AbstractC93754aD.A1J(file);
                try {
                    optionalM407of = Optional.m407of(Q7E.A00(file));
                    C24750yX.A0F(optionalM407of);
                } catch (C5JP | C55164Rbd unused) {
                    optionalM407of = Absent.INSTANCE;
                    C24750yX.A0F(optionalM407of);
                }
                if (optionalM407of.isPresent()) {
                    Object obj = optionalM407of.get();
                    C24750yX.A0C(obj);
                    arrayListA0t2.add(obj);
                }
            }
        }
        Iterator it = arrayListA0t2.iterator();
        while (it.hasNext()) {
            QQ1 qq1 = (QQ1) it.next();
            if (i == qq1.A00 && str.equals(qq1.A04) && str2.equals(qq1.A05)) {
                arrayListA0t.add(qq1);
            }
        }
        if (arrayListA0t.isEmpty()) {
            throw new C5JP(C18N.A0x(Locale.US, "No QT files found for build %d and locale %s and user %s", Arrays.copyOf(new Object[]{Integer.valueOf(i), str, str2}, 3)));
        }
        if (arrayListA0t.isEmpty()) {
            throw AnonymousClass001.A0P("Expecting at least one QT file");
        }
        Object objMax = Collections.max(arrayListA0t, RX0.A00);
        C24750yX.A0C(objMax);
        QQ1 qq12 = (QQ1) objMax;
        arrayListA0t.remove(qq12);
        try {
            File file2 = qq12.A02;
            if (file2 == null) {
                Preconditions.checkNotNull(file2);
                throw C0RU.createAndThrow();
            }
            byte[] bArrA00 = C101564oY.A00(file2);
            if (bArrA00 == null) {
                throw AnonymousClass001.A0O();
            }
            String str3 = qq12.A03;
            C24750yX.A0G(str3, 1);
            if (!str3.equals(C0DI.A04(bArrA00, "MD5"))) {
                qq12.A02.delete();
                throw new C160147f0(C18N.A0x(Locale.US, "Failed to verify QT file content for build %d and locale %s and user %s", Arrays.copyOf(new Object[]{Integer.valueOf(i), str, str2}, 3)));
            }
            Iterator it2 = arrayListA0t.iterator();
            while (it2.hasNext()) {
                ((QQ1) it2.next()).A02.delete();
            }
            return qq12;
        } catch (IOException e) {
            throw AnonymousClass001.A0U(e);
        }
    }
}
