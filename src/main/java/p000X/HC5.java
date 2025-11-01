package p000X;

import com.facebook.contacts.picker.SingleTapActionConfig;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class HC5 implements Runnable {
    public static final String __redex_internal_original_name = "HiddenUsersFragmentController$hiddenUsersReceived$1";
    public final /* synthetic */ C32818Fcf A00;
    public final /* synthetic */ ImmutableList A01;

    public HC5(C32818Fcf c32818Fcf, ImmutableList immutableList) {
        this.A00 = c32818Fcf;
        this.A01 = immutableList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C32818Fcf c32818Fcf = this.A00;
        if (c32818Fcf.A02.isResumed()) {
            C30469EOt c30469EOt = c32818Fcf.A07;
            ImmutableList immutableList = this.A01;
            List list = c30469EOt.A09;
            list.clear();
            if (C273418w.A0B(((C57772iK) AbstractC29061Hl.A06(c30469EOt.A04, 99682)).A04).Ac7(C57782iL.A0X, false)) {
                FUx fUx = new FUx();
                fUx.A00 = 0;
                fUx.A01 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                list.add(fUx);
            }
            if (immutableList != null) {
                Iterator<E> it = immutableList.iterator();
                while (it.hasNext()) {
                    User userA0Z = C18N.A0Z(it);
                    EnumC32524FOa enumC32524FOa = EnumC32524FOa.UNKNOWN;
                    EnumC32537FOn enumC32537FOn = EnumC32537FOn.A0B;
                    String str = c30469EOt.A08;
                    SingleTapActionConfig singleTapActionConfig = new SingleTapActionConfig();
                    singleTapActionConfig.A01 = str;
                    singleTapActionConfig.A00 = null;
                    singleTapActionConfig.A02 = false;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    GJC gjcA00 = GJC.A00(enumC32524FOa, enumC32537FOn, userA0Z, C0RG.A0C);
                    gjcA00.A04 = C0RG.A0u;
                    gjcA00.A09 = false;
                    gjcA00.A0B = false;
                    gjcA00.A0A = true;
                    gjcA00.A01 = singleTapActionConfig;
                    EYC eyc = new EYC(gjcA00);
                    FUx fUx2 = new FUx();
                    fUx2.A00 = 1;
                    fUx2.A01 = eyc;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    list.add(fUx2);
                }
            }
            c30469EOt.A07();
        }
    }
}
