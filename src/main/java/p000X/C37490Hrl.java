package p000X;

import android.view.ViewGroup;
import com.facebook.stickers.model.Sticker;

/* renamed from: X.Hrl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37490Hrl extends AbstractC56454S8e {
    public static final AbstractC57285SkJ A00 = new C37484Hrc(0);

    public C37490Hrl() {
        super(A00);
        A0D(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0063  */
    @Override // p000X.C4K7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A0E(C44C c44c) {
        boolean z;
        C37573Ht7 c37573Ht7 = (C37573Ht7) c44c;
        C24750yX.A0G(c37573Ht7, 0);
        Integer num = c37573Ht7.A00;
        if (num != null) {
            JB8 jb8 = (JB8) AbstractC36437HSs.A10(this, num.intValue());
            if (jb8 instanceof C37879HzV) {
                C37879HzV c37879HzV = (C37879HzV) jb8;
                JQY jqy = c37879HzV.A04;
                C22641Ap3 c22641Ap3 = c37879HzV.A02;
                String str = c22641Ap3.A07;
                C24750yX.A0G(str, 0);
                ((C48160Muu) C273418w.A0D(jqy.A01)).A03.add(str);
                JS2 js2 = c37879HzV.A05;
                int i = c37879HzV.A01;
                C38992Ie8 c38992Ie8 = js2.A02;
                C40731JQa c40731JQa = c38992Ie8.A0L;
                if (c40731JQa != null) {
                    Sticker sticker = c22641Ap3.A06;
                    C24750yX.A0G(sticker, 0);
                    c40731JQa.A01.A03.CWd(sticker, C5VY.A0E, "", i, false);
                }
                if (c38992Ie8.A0P) {
                    C40988JaI c40988JaI = (C40988JaI) C273418w.A0D(c38992Ie8.A07);
                    if (C18P.A1Z(c38992Ie8.A0N)) {
                        z = c22641Ap3.A01 != null;
                    }
                    c40988JaI.A03(c22641Ap3, i, z, js2.A01.A1T());
                }
            }
        }
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        C37573Ht7 c37573Ht7 = (C37573Ht7) c44c;
        C24750yX.A0G(c37573Ht7, 0);
        JB8 jb8 = (JB8) AbstractC36437HSs.A10(this, i);
        c37573Ht7.A00 = Integer.valueOf(i);
        jb8.A02(c37573Ht7, i);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        return new C37573Ht7(AbstractC22353AkE.A0F(ECH.A06(viewGroup), viewGroup, i, false));
    }

    @Override // p000X.C4K7
    public long getItemId(int i) {
        return ((JB8) AbstractC36437HSs.A10(this, i)).A00();
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        return ((JB8) AbstractC36437HSs.A10(this, i)).A01();
    }
}
