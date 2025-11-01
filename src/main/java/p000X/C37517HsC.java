package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.widget.text.BetterTextView;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.HsC, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37517HsC extends C4K7 {
    public JN2 A00;
    public final Context A04 = FbInjector.A00();
    public final C273418w A03 = AbstractC165607oQ.A0O();
    public final C273418w A02 = C273318u.A00(114804);
    public ImmutableList A01 = C18N.A0c();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public void Bro(C44C c44c, int i) {
        C24750yX.A0G(c44c, 0);
        int itemViewType = getItemViewType(i);
        ImmutableList immutableList = this.A01;
        if (itemViewType != 0) {
            E e = immutableList.get(i);
            C24750yX.A0K(e, "null cannot be cast to non-null type com.facebook.messaging.montage.composer.art.bottomsheetpicker.HeaderSearchResultsItem");
            String str = ((C42560KCg) e).A00;
            if (str != null) {
                ((C37580HtE) c44c).A00.setText(str);
                return;
            }
            return;
        }
        E e2 = immutableList.get(i);
        C24750yX.A0K(e2, "null cannot be cast to non-null type com.facebook.messaging.montage.composer.art.bottomsheetpicker.EmojiSearchResultItem");
        Emoji emoji = ((C42559KCf) e2).A00;
        if (emoji != null) {
            ((AbstractC37596HtV) c44c).A0A(emoji);
        }
    }

    @Override // p000X.C4K7
    public C44C Byn(ViewGroup viewGroup, int i) throws Resources.NotFoundException {
        C44C c44c;
        C24750yX.A0G(viewGroup, 0);
        Context context = this.A04;
        int width = ((viewGroup.getWidth() - (context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f19000e) * 3)) - (context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190014) * 2)) / 4;
        if (i == 0) {
            C44C c44cByo = ((C42528KBa) C273418w.A0D(this.A02)).Byo(viewGroup);
            View view = c44cByo.A0I;
            AbstractC36440HSv.A0y(view, -1, width);
            view.setOnClickListener(new ViewOnClickListenerC42226Jzj(this, AbstractC93734aB.A1C(c44cByo)));
            c44c = c44cByo;
        } else if (i == 1) {
            CallerContext callerContext = FbDraweeView.A02;
            FbDraweeView fbDraweeView = new FbDraweeView(viewGroup.getContext());
            String strA0k = AbstractC93744aC.A0k(context.getResources(), 2132027324);
            C46R c46r = new C46R(-1, width);
            int iA02 = AbstractC165627oS.A02(context);
            c46r.setMargins(iA02, iA02, iA02, iA02);
            fbDraweeView.setLayoutParams(c46r);
            fbDraweeView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            C44C ht2 = new Ht2(fbDraweeView);
            fbDraweeView.setOnClickListener(new ViewOnClickListenerC42227Jzk(this, AbstractC93734aB.A1C(ht2)));
            fbDraweeView.setContentDescription(strA0k);
            fbDraweeView.A0B(InterfaceC84623wX.A05);
            c44c = ht2;
        } else if (i != 2) {
            C273418w.A06(this.A03).DBI("BottomSheetSearchResultsAdapter", StringLocaleUtil.A00("Invalid viewtype %d", AnonymousClass001.A1Z(i)));
            c44c = null;
        } else {
            View viewInflate = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e00bd, viewGroup, false);
            List list = C44C.A0J;
            C24750yX.A0F(viewInflate);
            C24750yX.A0G(viewInflate, 1);
            C37580HtE c37580HtE = new C37580HtE(viewInflate);
            c37580HtE.A00 = (BetterTextView) viewInflate;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c44c = c37580HtE;
        }
        C24750yX.A0K(c44c, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
        return c44c;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A01.size();
    }

    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        return ((InterfaceC44284Ku5) this.A01.get(i)).getType();
    }
}
