package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.text.BetterTextView;
import com.facebook.widget.tiles.ThreadTileView;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KFF implements InterfaceC44320Kuf {
    public Context A00;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.widget.ImageView, com.facebook.drawee.fbpipeline.FbDraweeView] */
    private C39226Ijs A00(FbUserSession fbUserSession, ThreadSummary threadSummary, EnumC46592MHa enumC46592MHa, String str, String str2, String str3, String str4, boolean z) {
        ThreadTileView threadTileView;
        Context context = this.A00;
        C39226Ijs c39226Ijs = new C39226Ijs(context, null, 0);
        c39226Ijs.A03 = AbstractC36439HSu.A0Q();
        c39226Ijs.A05 = AbstractC36440HSv.A0Q();
        c39226Ijs.A0E(C01932._name_removed__res_0x7f1e05f7);
        c39226Ijs.A00 = context;
        c39226Ijs.A02 = AbstractC36436HSr.A0S(c39226Ijs, R.id._name_removed__res_0x7f0b1712);
        c39226Ijs.A0B = (ThreadTileView) AbstractC07540Bh.A02(c39226Ijs, R.id._name_removed__res_0x7f0b16dc);
        c39226Ijs.A0A = AbstractC93764aE.A0P(c39226Ijs, R.id._name_removed__res_0x7f0b1707);
        c39226Ijs.A09 = AbstractC93764aE.A0P(c39226Ijs, R.id._name_removed__res_0x7f0b15d0);
        c39226Ijs.A07 = AbstractC93764aE.A0P(c39226Ijs, R.id._name_removed__res_0x7f0b0d24);
        c39226Ijs.A08 = AbstractC93764aE.A0P(c39226Ijs, R.id._name_removed__res_0x7f0b13ed);
        c39226Ijs.A01 = AbstractC36436HSr.A0O(c39226Ijs, R.id._name_removed__res_0x7f0b0c68);
        BetterTextView betterTextViewA0P = AbstractC93764aE.A0P(c39226Ijs, R.id._name_removed__res_0x7f0b0c69);
        c39226Ijs.A06 = betterTextViewA0P;
        K0A.A02(betterTextViewA0P, context, c39226Ijs, 60);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c39226Ijs.A04 = enumC46592MHa;
        if (threadSummary == null) {
            ?? r7 = c39226Ijs.A02;
            AbstractC36436HSr.A0y(c39226Ijs.A00, r7, C01892.dollar_glyph_lock);
            threadTileView = r7;
        } else {
            C36571hz c36571hz = (C36571hz) C1C7.A04(fbUserSession, 16670);
            ThreadTileView threadTileView2 = c39226Ijs.A0B;
            EnumC51172Oe enumC51172Oe = EnumC51172Oe.A0V;
            C0M4 c0m4 = c36571hz.A07;
            AnonymousClass066.A01(c0m4.get(), "Participant utils cannot be null");
            C51162Od c51162Od = new C51162Od();
            c51162Od.A03 = (C51182Of) c36571hz.A0A.get();
            ImmutableList immutableListA0B = ((C2NJ) c0m4.get()).A0B(threadSummary);
            if (immutableListA0B.size() < 2) {
                C36571hz.A09(threadSummary, c36571hz, immutableListA0B.size());
                c51162Od.A0A = true;
            } else {
                c51162Od.A07 = C36571hz.A07(c36571hz, immutableListA0B, true);
            }
            c51162Od.A01(enumC51172Oe);
            threadTileView2.A01(c51162Od.A00());
            threadTileView = threadTileView2;
        }
        threadTileView.setVisibility(0);
        BetterTextView betterTextView = c39226Ijs.A0A;
        betterTextView.setVisibility(AbstractC36441HSw.A01(betterTextView, str));
        BetterTextView betterTextView2 = c39226Ijs.A09;
        betterTextView2.setVisibility(AbstractC36441HSw.A01(betterTextView2, str2));
        BetterTextView betterTextView3 = c39226Ijs.A07;
        betterTextView3.setVisibility(AbstractC36441HSw.A01(betterTextView3, str3));
        Integer num = C0RG.A01;
        C2KC.A01(betterTextView3, num);
        BetterTextView betterTextView4 = c39226Ijs.A08;
        betterTextView4.setVisibility(AbstractC36441HSw.A01(betterTextView4, str4));
        C2KC.A01(betterTextView4, num);
        c39226Ijs.A01.setVisibility(AbstractC165627oS.A01(z ? 1 : 0));
        return c39226Ijs;
    }

    @Override // p000X.InterfaceC44320Kuf
    public InterfaceC44319Kue B4t(FbUserSession fbUserSession, ThreadSummary threadSummary, EnumC46592MHa enumC46592MHa) throws Resources.NotFoundException {
        String string;
        String string2;
        Resources resources;
        int i;
        String string3;
        String string4;
        ThreadSummary threadSummary2;
        int iOrdinal = enumC46592MHa.ordinal();
        boolean z = true;
        if (iOrdinal == 1) {
            Context context = this.A00;
            string = context.getResources().getString(2132029465);
            string2 = context.getResources().getString(2132029464);
            resources = context.getResources();
            i = 2132029463;
        } else {
            if (iOrdinal == 3) {
                Context context2 = this.A00;
                string = context2.getResources().getString(2132029473);
                string2 = context2.getResources().getString(2132029472);
                string4 = context2.getResources().getString(2132029470);
                string3 = context2.getResources().getString(2132029471);
                z = false;
                threadSummary2 = threadSummary;
                return A00(fbUserSession, threadSummary2, enumC46592MHa, string, string2, string4, string3, z);
            }
            if (iOrdinal == 2) {
                Context context3 = this.A00;
                string = context3.getResources().getString(2132029468);
                string2 = context3.getResources().getString(2132029467);
                resources = context3.getResources();
                i = 2132029466;
            } else {
                if (iOrdinal != 0) {
                    throw AnonymousClass002.A05(enumC46592MHa, "Invalid PaymentAwarenessMode provided: ", AnonymousClass001.A0k());
                }
                Context context4 = this.A00;
                string = context4.getResources().getString(2132029476);
                string2 = context4.getResources().getString(2132029475);
                resources = context4.getResources();
                i = 2132029474;
            }
        }
        string4 = resources.getString(i);
        threadSummary2 = null;
        string3 = null;
        return A00(fbUserSession, threadSummary2, enumC46592MHa, string, string2, string4, string3, z);
    }
}
