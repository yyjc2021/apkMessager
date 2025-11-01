package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wellbeing.selfremediation.block.group.blockmember.BlockMemberFragment;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.util.List;

/* renamed from: X.Gub */
/* loaded from: classes7.dex */
public final class C35574Gub implements UBW {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C35508GtX A01;
    public final /* synthetic */ List A02;

    public C35574Gub(C35508GtX c35508GtX, List list, long j) {
        this.A01 = c35508GtX;
        this.A02 = list;
        this.A00 = j;
    }

    @Override // p000X.UBW
    public void onClick(View view) {
        C35508GtX c35508GtX = this.A01;
        C1722582r c1722582r = c35508GtX.A0C;
        List list = this.A02;
        long j = this.A00;
        FbUserSession fbUserSession = c35508GtX.A02;
        C24750yX.A0H(list, 0, fbUserSession);
        if (list.size() != 1 || ((GLG) C273418w.A0D(c1722582r.A04)).A03()) {
            C35508GtX c35508GtX2 = c1722582r.A03;
            C24750yX.A0F(c35508GtX2);
            BlockMemberFragment blockMemberFragmentA00 = AbstractC33421FpM.A00(AbstractC22352AkD.A0b(c35508GtX2.A09), FNA.A0H);
            blockMemberFragmentA00.A0x(c35508GtX2.A01, "BlockMemberFragment");
            blockMemberFragmentA00.A05 = new Fz0(c35508GtX2);
        } else {
            C35508GtX c35508GtX3 = c1722582r.A03;
            C24750yX.A0F(c35508GtX3);
            UserKey userKey = ((User) list.get(0)).A0n;
            C24750yX.A0C(userKey);
            AbstractC165617oR.A0L(c35508GtX3.A08).A00(c35508GtX3.A00, c35508GtX3.A02, userKey).A02(new DM3(c35508GtX3, 5));
        }
        C24750yX.A0F(c1722582r.A03);
        C35508GtX c35508GtX4 = c1722582r.A03;
        C24750yX.A0F(c35508GtX4);
        c35508GtX4.dismiss();
        EnumC32520FNw enumC32520FNw = c1722582r.A01;
        Context context = c1722582r.A00;
        if (enumC32520FNw == null || context == null) {
            return;
        }
        AbstractC272018e.A05(100607);
        new C34447GSv(fbUserSession, context).A0H(enumC32520FNw, FNA.A0H, String.valueOf(j));
    }
}
