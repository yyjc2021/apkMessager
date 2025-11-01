package p000X;

import android.content.Context;
import android.view.View;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.instagram.common.p124ui.widget.reboundviewpager.ReboundViewPager;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EI1 {
    public int A00;
    public int A01;
    public int A02;
    public DialogC39082Ift A03;
    public HPA A04;
    public MontageBucket A05;
    public FwU A06;
    public EOO A07;
    public EOP A08;
    public EOu A09;
    public C133746Pz A0A;
    public ImmutableList A0B;
    public C4G6 A0C;
    public ReboundViewPager A0D;
    public ReboundViewPager A0E;
    public List A0F;
    public List A0G;
    public C30347EJe A0H;
    public String A0I;
    public List A0J;
    public final Context A0K;
    public final FbUserSession A0P;
    public final HTL A0Q;
    public final C33189FlQ A0S;
    public final C33191FlS A0T;
    public final C273418w A0O = C273318u.A00(101133);
    public final C273418w A0N = C273318u.A00(83179);
    public final C273418w A0M = C273518x.A00(100179);
    public final C273418w A0L = AbstractC165607oQ.A0M();
    public final C2Pl A0R = (C2Pl) C272118f.A01(98439);

    public EI1(FbUserSession fbUserSession, Context context) {
        this.A0P = fbUserSession;
        this.A0K = context;
        this.A0S = (C33189FlQ) AbstractC272018e.A07(context, 101131);
        this.A0T = (C33191FlS) AbstractC272018e.A07(context, 101132);
        this.A0Q = (HTL) AbstractC272018e.A07(context, 245);
        this.A0A = ECH.A0e(ECG.A0O(context));
    }

    /* JADX WARN: Finally extract failed */
    private final void A00(FbUserSession fbUserSession) {
        C30347EJe c30347EJeA0n = this.A0H;
        if (c30347EJeA0n == null) {
            c30347EJeA0n = this.A0Q.A0n(this.A0K, fbUserSession);
            this.A0H = c30347EJeA0n;
        }
        c30347EJeA0n.A00 = new C35208Gmt(this);
        c30347EJeA0n.A00(this.A0I, this.A0F);
        C30347EJe c30347EJe = this.A0H;
        if (c30347EJe != null) {
            List list = this.A0G;
            List list2 = this.A0J;
            if (list == null || list.isEmpty() || list2 == null || list2.isEmpty()) {
                return;
            }
            C4MP c4mp = (C4MP) c30347EJe.A03.get();
            EDM edmA00 = EDM.A00(c30347EJe, 47);
            AbstractC272018e.A0F(c4mp);
            try {
                C30609EWb c30609EWb = new C30609EWb();
                c30609EWb.A00 = fbUserSession;
                c30609EWb.A01 = C271918d.A00(16761);
                c30609EWb.A02 = edmA00;
                c30609EWb.A03 = list2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                c30609EWb.A01(list);
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
    }

    public static final void A01(FbUserSession fbUserSession, MontageBucket montageBucket, EI1 ei1, ImmutableList immutableList, ImmutableList immutableList2, C4G6 c4g6, String str, int i, int i2) {
        UserKey userKey;
        ImmutableList immutableList3;
        if (C18N.A1X(C1CO.A03(), 72340842838169568L) && ei1.A04()) {
            return;
        }
        if (ei1.A0F == immutableList && C24750yX.areEqual(ei1.A05, montageBucket) && ei1.A01 == i && C24750yX.areEqual(ei1.A0B, immutableList2) && C24750yX.areEqual(ei1.A0C, c4g6) && C24750yX.areEqual(ei1.A0I, str) && ei1.A00 == i2) {
            return;
        }
        ei1.A01 = i;
        ei1.A0F = immutableList;
        ei1.A0B = immutableList2;
        ei1.A0C = c4g6;
        ei1.A0I = str;
        ei1.A05 = montageBucket;
        ei1.A00 = i2;
        ei1.A0G = AnonymousClass001.A0t();
        ei1.A0J = AnonymousClass001.A0t();
        if (montageBucket != null && (immutableList3 = montageBucket.A03) != null) {
            int size = immutableList3.size();
            for (int i3 = 0; i3 < size; i3++) {
                List list = ei1.A0G;
                if (list != null) {
                    ImmutableList immutableList4 = ECF.A0s(immutableList3, i3).A0D;
                    C24750yX.A0C(immutableList4);
                    list.add(immutableList4);
                }
                List list2 = ei1.A0J;
                if (list2 != null) {
                    String str2 = ECF.A0s(immutableList3, i3).A0G;
                    C24750yX.A0C(str2);
                    list2.add(str2);
                }
            }
        }
        C30345EJc c30345EJc = (C30345EJc) C1C7.A05(fbUserSession, 98512);
        if (c30345EJc != null && str != null) {
            c30345EJc.A00(ei1.A0B, str);
            c30345EJc.A01(ei1.A0C, str);
        }
        ImmutableList immutableListA00 = null;
        String str3 = (montageBucket == null || (userKey = montageBucket.A02) == null) ? null : userKey.f3830id;
        List list3 = ei1.A0F;
        if (list3 != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : list3) {
                if (!((MontageUser) obj).A01.f3830id.equals(str3)) {
                    arrayListA0t.add(obj);
                }
            }
            immutableListA00 = AbstractC07670Bu.A00(arrayListA0t);
        }
        ei1.A0F = immutableListA00;
        ei1.A00(fbUserSession);
        EOu eOu = ei1.A09;
        if (eOu != null) {
            ImmutableList immutableList5 = ei1.A0B;
            C4G6 c4g62 = ei1.A0C;
            List list4 = eOu.A0B;
            list4.clear();
            if (immutableList != null) {
                list4.addAll(immutableList);
            }
            eOu.A00 = i;
            eOu.A0A = immutableList5;
            eOu.A08 = c4g62;
            EOu.A00(eOu);
            eOu.A07();
        }
        EOP eop = ei1.A08;
        if (eop != null) {
            eop.A06 = ei1.A0G;
            eop.A04 = montageBucket;
            AbstractC17590kg.A00(eop, 889470705);
        }
    }

    public static final void A02(EI1 ei1) {
        Context context = ei1.A0K;
        NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("messenger_montage_viewer_sheet_story_add_cell");
        C6HV c6hv = C6HV.A0X;
        AbstractC10200Or.A09(context, MontageComposerActivity.A1A(context, AbstractC147896v0.A02(context, (C81463qK) C273418w.A0D(ei1.A0N), C6HZ.A04, c6hv), navigationTriggerA03));
    }

    public final void A03() {
        Window window;
        if (this.A03 == null || !A04()) {
            return;
        }
        DialogC39082Ift dialogC39082Ift = this.A03;
        if (dialogC39082Ift != null && (window = dialogC39082Ift.getWindow()) != null) {
            View decorView = window.getDecorView();
            C24750yX.A0C(decorView);
            decorView.setOnSystemUiVisibilityChangeListener(null);
            int i = this.A02;
            View decorView2 = window.getDecorView();
            C24750yX.A0C(decorView2);
            decorView2.setSystemUiVisibility(i);
        }
        DialogC39082Ift dialogC39082Ift2 = this.A03;
        if (dialogC39082Ift2 != null) {
            dialogC39082Ift2.dismiss();
        }
        this.A03 = null;
    }

    public final boolean A04() {
        DialogC39082Ift dialogC39082Ift = this.A03;
        return dialogC39082Ift != null && dialogC39082Ift.isShowing();
    }
}
