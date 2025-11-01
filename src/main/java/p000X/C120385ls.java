package p000X;

import android.content.Context;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$drawable.C01903;
import com.google.common.base.Preconditions;

/* renamed from: X.5ls */
/* loaded from: classes4.dex */
public final class C120385ls {
    public Context A00;
    public InterfaceC163627kl A01;
    public D5Q A02;
    public InterfaceC76673fl A03;
    public final C0M4 A05;
    public final C0M4 A07;
    public final C0M4 A06 = new C271818c(65892);
    public final C0M4 A08 = new C271818c(100027);
    public final C0M4 A04 = new C271918d((InterfaceC76673fl) null, 65696);

    public C120385ls(C45U c45u) {
        Context context = (Context) AbstractC272018e.A09(null, 66026);
        this.A00 = context;
        this.A07 = new C27801Bb(context, 65901);
        this.A05 = new C271818c(65727);
        this.A03 = c45u.BBz();
    }

    public static C1518378o A00(Context context, InboxAdsData inboxAdsData) {
        CharSequence string;
        C1518378o c1518378o = new C1518378o();
        c1518378o.A04 = true;
        c1518378o.A02 = "";
        GSX gsx = new GSX();
        gsx.A02 = 29;
        C1518378o.A00(gsx, c1518378o, 2132026095);
        GSX gsx2 = new GSX();
        gsx2.A02 = 30;
        C1518378o.A00(gsx2, c1518378o, 2132026096);
        GSX gsx3 = new GSX();
        gsx3.A02 = 31;
        if (inboxAdsData.A03().getBooleanQueryParameter("show_ad_choices", false)) {
            ImageSpan imageSpan = new ImageSpan(context, C01903.fb_ic_ad_choice_24);
            C0DK c0dk = new C0DK(context.getResources(), new SpannableStringBuilder());
            c0dk.A05(imageSpan, 33);
            c0dk.A03("\u00a0");
            c0dk.A01();
            c0dk.A03("\u00a0");
            c0dk.A02(2132026098);
            string = c0dk.A00();
        } else {
            string = context.getString(2132026098);
        }
        gsx3.A05 = string;
        c1518378o.A03.add(new MenuDialogItem(gsx3));
        GSX gsx4 = new GSX();
        gsx4.A02 = 32;
        C1518378o.A00(gsx4, c1518378o, 2132026181);
        return c1518378o;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(Context context, C0X0 c0x0, FbUserSession fbUserSession, final InboxAdsData inboxAdsData, final C120385ls c120385ls, EnumC113335Tj enumC113335Tj, int i) {
        EnumC113315Th enumC113315Th;
        InterfaceC163627kl interfaceC163627kl;
        C140926iV c140926iV;
        Uri uriA03;
        EnumC93794aH enumC93794aH;
        switch (i) {
            case 29:
                enumC113315Th = EnumC113315Th.A0B;
                InterfaceC36291HMr interfaceC36291HMr = new InterfaceC36291HMr() { // from class: X.KBh
                    @Override // p000X.InterfaceC36291HMr
                    public final void C4C(Integer num) {
                        C120385ls c120385ls2 = c120385ls;
                        if (num == C0RG.A0j) {
                            c120385ls2.A06.get();
                        }
                    }
                };
                C0M4 c0m4 = c120385ls.A04;
                HRJ hrj = (HRJ) c0m4.get();
                ThreadKey threadKeyA02 = ((C51S) c120385ls.A07.get()).A02(Long.parseLong(inboxAdsData.A06().A17));
                Preconditions.checkNotNull(threadKeyA02);
                hrj.D9n(c0x0, fbUserSession, enumC113335Tj, threadKeyA02, enumC113315Th, AbstractC121995on.A00(inboxAdsData).A0C);
                ((HRJ) c0m4.get()).A5R(interfaceC36291HMr);
                interfaceC163627kl = c120385ls.A01;
                if (interfaceC163627kl == null) {
                    interfaceC163627kl.BoA();
                    break;
                } else {
                    C18N.A0I(c120385ls.A05).DBR("InboxAdsSettingsController", "Hide ad fail: listener null");
                    break;
                }
            case 30:
                enumC113315Th = EnumC113315Th.A0L;
                InterfaceC36291HMr interfaceC36291HMr2 = new InterfaceC36291HMr() { // from class: X.KBh
                    @Override // p000X.InterfaceC36291HMr
                    public final void C4C(Integer num) {
                        C120385ls c120385ls2 = c120385ls;
                        if (num == C0RG.A0j) {
                            c120385ls2.A06.get();
                        }
                    }
                };
                C0M4 c0m42 = c120385ls.A04;
                HRJ hrj2 = (HRJ) c0m42.get();
                ThreadKey threadKeyA022 = ((C51S) c120385ls.A07.get()).A02(Long.parseLong(inboxAdsData.A06().A17));
                Preconditions.checkNotNull(threadKeyA022);
                hrj2.D9n(c0x0, fbUserSession, enumC113335Tj, threadKeyA022, enumC113315Th, AbstractC121995on.A00(inboxAdsData).A0C);
                ((HRJ) c0m42.get()).A5R(interfaceC36291HMr2);
                interfaceC163627kl = c120385ls.A01;
                if (interfaceC163627kl == null) {
                }
                break;
            case 31:
                c140926iV = (C140926iV) c120385ls.A08.get();
                uriA03 = inboxAdsData.A03();
                enumC93794aH = EnumC93794aH.A0Q;
                c140926iV.A0L(context, uriA03, fbUserSession, enumC93794aH);
                break;
            case 32:
                c140926iV = (C140926iV) c120385ls.A08.get();
                uriA03 = inboxAdsData.A00();
                enumC93794aH = EnumC93794aH.A0M;
                c140926iV.A0L(context, uriA03, fbUserSession, enumC93794aH);
                break;
        }
        return true;
    }
}
