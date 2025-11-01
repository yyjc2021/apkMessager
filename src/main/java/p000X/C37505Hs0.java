package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hs0 */
/* loaded from: classes8.dex */
public final class C37505Hs0 extends C4K7 {
    public FbUserSession A00;
    public EnumC39923Ix6 A01;
    public ImmutableList A02;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x005d  */
    @Override // p000X.C4K7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bro(C44C c44c, int i) {
        String string;
        if (this.A01 != null) {
            c44c.A0I.setRotation(AbstractC36437HSs.A0K(r0));
        }
        View view = c44c.A0I;
        Resources resources = view.getResources();
        if (getItemViewType(i) == 1) {
            Preconditions.checkNotNull(this.A02);
            EffectItem effectItem = (EffectItem) ((BaseItem) this.A02.get(i));
            string = (effectItem == null || effectItem.A0G.ordinal() != 0) ? null : resources.getString(2132027137);
        }
        view.setContentDescription(string);
        Preconditions.checkNotNull(this.A02);
        BaseItem baseItem = (BaseItem) this.A02.get(i);
        C39197Iiv c39197Iiv = (C39197Iiv) view;
        FbUserSession fbUserSession = this.A00;
        Uri uri = baseItem.A01;
        if (uri == null && (uri = baseItem.A02) == null) {
            throw AnonymousClass001.A0O();
        }
        FbDraweeView fbDraweeView = c39197Iiv.A00;
        AbstractC1286864n.A05(fbDraweeView, fbDraweeView.A00.A01(), C53Y.A01(C2CD.A00(uri)), C39197Iiv.A03);
        c39197Iiv.setTag(R.id._name_removed__res_0x7f0b0ed7, baseItem);
        c39197Iiv.setTag(R.id._name_removed__res_0x7f0b0ed8, this.A02);
        if (baseItem instanceof EffectItem) {
            c39197Iiv.A0U(fbUserSession, ((AbstractC36549HYc) C1C7.A04(fbUserSession, 114903)).A00.A02((EffectItem) baseItem));
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.C4K7
    public C44C Byn(ViewGroup viewGroup, int i) {
        if (i != 0 && i != 1) {
            throw AbstractC10760Rg.A03("Unknown viewtype: ", i);
        }
        CallerContext callerContext = C39197Iiv.A03;
        Context context = viewGroup.getContext();
        C24750yX.A0G(context, 1);
        C39197Iiv c39197Iiv = new C39197Iiv(context, null, 0);
        c39197Iiv.A01 = C273318u.A00(534);
        c39197Iiv.A0T(C01932._name_removed__res_0x7f1e00a1);
        c39197Iiv.A00 = AbstractC36436HSr.A0S(c39197Iiv, R.id._name_removed__res_0x7f0b020f);
        C4MP c4mp = (C4MP) C273418w.A0D(c39197Iiv.A01);
        FbDraweeView fbDraweeViewA0S = AbstractC36436HSr.A0S(c39197Iiv, R.id._name_removed__res_0x7f0b0210);
        AbstractC272018e.A0F(c4mp);
        try {
            J3J j3j = new J3J();
            j3j.A01 = C271918d.A00(114818);
            j3j.A00 = fbDraweeViewA0S;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c39197Iiv.A02 = j3j;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return new EPC(c39197Iiv);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        ImmutableList immutableList = this.A02;
        if (immutableList == null) {
            return 0;
        }
        return immutableList.size();
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        Preconditions.checkNotNull(this.A02);
        return this.A02.get(i) instanceof EffectItem ? 1 : 0;
    }
}
