package p000X;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QRb {
    public static final Map A05 = C05A.A0D(C18N.A17("ig4a_media_accuracy_dyn_sampling", "gk:ig4a_media_accuracy_dyn_sampling"), C18N.A17("ig4a_media_accuracy_async_beta_channels", "gk:ig4a_media_accuracy_async_beta_channels"));
    public C52816Ptu A00;
    public File A01;
    public String A02;
    public String A03;
    public Set A04;

    public final File A00(String str, long j) throws IOException {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A02);
        sbA0k.append(j);
        sbA0k.append('_');
        String strA0n = C18P.A0n(str, "_ready.png", sbA0k);
        File file = this.A01;
        if (!file.exists()) {
            file.mkdir();
        }
        File fileA0F = AnonymousClass001.A0F(this.A01, strA0n);
        fileA0F.getCanonicalPath();
        return fileA0F;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0AK] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public final List A01(String str) {
        ?? c0ak;
        Long lA0h;
        P12 p12;
        C24750yX.A0G(str, 1);
        List list = null;
        try {
            File file = this.A01;
            String[] list2 = file.list(new C54703RJc(this));
            if (list2 != null) {
                c0ak = AnonymousClass001.A0t();
                for (String str2 : list2) {
                    List listA0N = AbstractC18130li.A0N(AbstractC18130li.A0E("_ready.png", AbstractC18130li.A0D(this.A02, str2)), new String[]{"_"}, 2);
                    if (listA0N.size() == 2 && (lA0h = AbstractC18180ln.A0h(C18N.A0w(listA0N, 0), 10)) != null) {
                        long jLongValue = lA0h.longValue();
                        String strA0i = AbstractC44811L6q.A0i(listA0N, 1);
                        String str3 = this.A03;
                        String strA0e = AbstractC44811L6q.A0e(AnonymousClass001.A0F(file, str2));
                        Integer num = C24750yX.areEqual(strA0i, str3) ? C0RG.A0C : C0RG.A01;
                        C24750yX.A0G(str3, 1);
                        C18O.A1O(strA0i, 2, num);
                        p12 = new P12();
                        p12.A06 = str3;
                        p12.A05 = strA0i;
                        p12.A03 = strA0e;
                        p12.A04 = "image/x-png";
                        p12.A00 = jLongValue;
                        p12.A02 = num;
                        p12.A07 = str;
                        p12.A01 = true;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        p12 = null;
                    }
                    if (p12 != null) {
                        c0ak.add(p12);
                    }
                }
            } else {
                c0ak = 0;
            }
        } catch (Throwable th) {
            c0ak = new C0AK(th);
        }
        Throwable thA00 = C0AW.A00(c0ak);
        if (thA00 == null) {
            list = c0ak;
        } else {
            this.A00.A01(C0RG.A00, null, null, null, null, null, thA00, null, null);
        }
        List list3 = list;
        return list3 == null ? C17700kr.A00 : list3;
    }

    public final void A02() {
        try {
            File file = this.A01;
            String[] list = file.list();
            C24750yX.A0C(list);
            for (String str : list) {
                A03(AbstractC44811L6q.A0e(AnonymousClass001.A0F(file, str)));
            }
        } catch (Throwable th) {
            C0AX.A00(th);
        }
    }

    public final void A03(String str) {
        Object c0ak;
        C24750yX.A0G(str, 0);
        try {
            c0ak = Boolean.valueOf(AnonymousClass001.A0G(str).delete());
        } catch (Throwable th) {
            c0ak = new C0AK(th);
        }
        Throwable thA00 = C0AW.A00(c0ak);
        if (thA00 != null) {
            this.A00.A01(C0RG.A00, null, null, null, null, null, thA00, C03S.A01(C18N.A17(AbstractC93724aA.A00(348), str)), null);
        }
    }
}
