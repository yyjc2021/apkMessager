package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public final class NO5 {
    public static final NO5 A00 = new NO5();

    public static final C44944LDo A00(Context context) {
        if (C18P.A1Z(AnonymousClass016.A00(C0RG.A0C, C50364OOa.A00))) {
            ArrayList arrayList = AbstractC48464N6e.A01(context).A00;
            if (arrayList.isEmpty()) {
                return null;
            }
            return (C44944LDo) AbstractC12100Xa.A0W(arrayList);
        }
        LBN lbn = LBN.A00;
        List listA02 = LBN.A02(LBN.A00(context));
        InterfaceC50494OVh interfaceC50494OVh = (InterfaceC50494OVh) ((listA02 == null || listA02.isEmpty()) ? null : LBN.A01(lbn, listA02));
        if (interfaceC50494OVh != null) {
            return interfaceC50494OVh.AcL();
        }
        return null;
    }

    public static final C44944LDo A01(Context context) {
        if (C18P.A1Z(AnonymousClass016.A00(C0RG.A0C, C50364OOa.A00))) {
            ArrayList arrayList = AbstractC48464N6e.A01(context).A00;
            if (arrayList.isEmpty()) {
                return null;
            }
            return (C44944LDo) arrayList.remove(ECF.A06(arrayList));
        }
        LBN lbn = LBN.A00;
        List listA02 = LBN.A02(LBN.A00(context));
        InterfaceC50494OVh interfaceC50494OVh = (InterfaceC50494OVh) ((listA02 == null || listA02.isEmpty()) ? null : LBN.A01(lbn, listA02));
        if (interfaceC50494OVh != null) {
            return interfaceC50494OVh.AcL();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final C44944LDo A02(String str, List list) {
        int iA05 = AnonymousClass001.A05(list);
        if (iA05 < 0) {
            return null;
        }
        while (true) {
            int i = iA05 - 1;
            Fragment fragment = (Fragment) list.get(iA05);
            if (fragment instanceof InterfaceC50494OVh) {
                C44944LDo c44944LDoAcL = ((InterfaceC50494OVh) fragment).AcL();
                if (c44944LDoAcL.A04(str)) {
                    return c44944LDoAcL;
                }
            } else {
                List listA11 = AbstractC22353AkE.A11(fragment.getChildFragmentManager());
                C24750yX.A0C(listA11);
                C44944LDo c44944LDoA02 = A02(str, listA11);
                if (c44944LDoA02 != null) {
                    return c44944LDoA02;
                }
            }
            if (i < 0) {
                return null;
            }
            iA05 = i;
        }
    }

    public final C44944LDo A03(Context context, String str) {
        if (!C18P.A1Z(AnonymousClass016.A00(C0RG.A0C, C50364OOa.A00))) {
            List listA02 = LBN.A02(LBN.A00(context));
            if (listA02 == null || listA02.isEmpty()) {
                return null;
            }
            return A02(str, listA02);
        }
        for (C44944LDo c44944LDo : AbstractC12100Xa.A0k(AbstractC48464N6e.A01(context).A00)) {
            if (c44944LDo.A04(str)) {
                return c44944LDo;
            }
        }
        return null;
    }
}
