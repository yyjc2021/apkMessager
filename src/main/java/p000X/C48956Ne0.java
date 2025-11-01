package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.Ne0, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48956Ne0 implements InterfaceC44628Kzm {
    public final /* synthetic */ EnumC36980HgU A00;
    public final /* synthetic */ String A01;

    public C48956Ne0(EnumC36980HgU enumC36980HgU, String str) {
        this.A01 = str;
        this.A00 = enumC36980HgU;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ae A[EDGE_INSN: B:37:0x00ae->B:31:0x00ae BREAK  A[LOOP:0: B:8:0x0038->B:11:0x004e], EDGE_INSN: B:40:0x00ae->B:31:0x00ae BREAK  A[LOOP:2: B:18:0x006a->B:30:0x00ac]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ae A[EDGE_INSN: B:37:0x00ae->B:31:0x00ae BREAK  A[LOOP:0: B:8:0x0038->B:11:0x004e]] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v1, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.InterfaceC44628Kzm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void ASV(Context context, C118825ig c118825ig, Integer num) {
        ?? A0t;
        C24750yX.A0G(context, 0);
        String str = this.A01;
        C24750yX.A0F(str);
        MEZ mez = new MEZ(this.A00);
        C24750yX.A0G(str, 1);
        if (C18P.A1Z(AnonymousClass016.A00(C0RG.A0C, C50364OOa.A00))) {
            ArrayList arrayList = AbstractC48464N6e.A01(context).A00;
            if (!arrayList.isEmpty()) {
                A0t = AnonymousClass001.A0t();
                int iA06 = ECF.A06(arrayList);
                if (iA06 >= 0) {
                    while (true) {
                        int i = iA06 - 1;
                        Object obj = arrayList.get(iA06);
                        C24750yX.A0C(obj);
                        C44944LDo c44944LDo = (C44944LDo) obj;
                        A0t.add(c44944LDo);
                        if (c44944LDo.A04(str)) {
                            break;
                        } else if (i < 0) {
                            break;
                        } else {
                            iA06 = i;
                        }
                    }
                    A0t = C17700kr.A00;
                } else {
                    A0t = C17700kr.A00;
                }
            }
        } else {
            List listA02 = LBN.A02(LBN.A00(context));
            if (listA02 != null && !listA02.isEmpty()) {
                A0t = AnonymousClass001.A0t();
                int iA05 = AnonymousClass001.A05(listA02);
                if (iA05 >= 0) {
                    while (true) {
                        int i2 = iA05 - 1;
                        LifecycleOwner lifecycleOwner = (Fragment) listA02.get(iA05);
                        if ((lifecycleOwner instanceof InterfaceC50494OVh) && (lifecycleOwner instanceof C09Z)) {
                            C44944LDo c44944LDoAcL = ((InterfaceC50494OVh) lifecycleOwner).AcL();
                            A0t.add(c44944LDoAcL);
                            if (c44944LDoAcL.A04(str)) {
                                break;
                            }
                        }
                        if (i2 < 0) {
                            break;
                        } else {
                            iA05 = i2;
                        }
                    }
                    A0t = C17700kr.A00;
                }
            }
        }
        if (A0t.isEmpty()) {
            throw AnonymousClass001.A0P("Cannot unwind without an existing bottom sheet.");
        }
        int iA052 = AnonymousClass001.A05(A0t);
        for (int i3 = 0; i3 < iA052; i3++) {
            ((OXK) A0t.get(i3)).AOr(new MEY(mez.A00), null);
        }
        ((OXK) A0t.get(AnonymousClass001.A05(A0t))).Chg(mez, str, false);
    }
}
