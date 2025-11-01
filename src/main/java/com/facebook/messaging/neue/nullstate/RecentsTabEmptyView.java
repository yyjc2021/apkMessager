package com.facebook.messaging.neue.nullstate;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.gating.MontageTabGatingUtil;
import com.facebook.messaging.nativepagereply.plugins.core.nullstate.PageInboxTabEmptyViewImplementation;
import com.facebook.messaging.neue.plugins.nullstate.inboxtabemptyview.MessengerInboxTabEmptyViewImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.proxygen.LigerHttpResponseHandler;
import com.facebook.systrace.Systrace;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC07540Bh;
import p000X.AbstractC18130li;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.C0AH;
import p000X.C0CT;
import p000X.C0DK;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18P;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1Y5;
import p000X.C1YA;
import p000X.C1YE;
import p000X.C24114BaZ;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C29131Ht;
import p000X.C2I4;
import p000X.C2KC;
import p000X.C34851ep;
import p000X.C3N6;
import p000X.C3N9;
import p000X.C45761zk;
import p000X.C48707NLu;
import p000X.C4DF;
import p000X.C58532jo;
import p000X.C58542jp;
import p000X.C58552jq;
import p000X.C58572jt;
import p000X.C58582ju;
import p000X.CLQ;
import p000X.EOG;
import p000X.EnumC34131dQ;
import p000X.EnumC34711eb;
import p000X.EnumC45771zl;
import p000X.HTS;
import p000X.InterfaceC90234Iy;

/* loaded from: classes2.dex */
public class RecentsTabEmptyView extends HTS {
    public C4DF A00;
    public MigColorScheme A01;

    public RecentsTabEmptyView(Context context) {
        super(context);
        this.A01 = LightColorScheme.A00();
        A02();
    }

    public static final SpannableString A00(Context context, Drawable drawable, TextView textView, String str) {
        SpannableString spannableString = new SpannableString(str);
        float fApplyDimension = TypedValue.applyDimension(1, 24.0f, context.getResources().getDisplayMetrics());
        float fApplyDimension2 = TypedValue.applyDimension(1, 6.0f, context.getResources().getDisplayMetrics());
        int i = (int) fApplyDimension;
        drawable.setBounds(0, 0, i, i);
        int i2 = (int) fApplyDimension2;
        C58572jt c58572jt = new C58572jt(drawable, i2, i2, 0);
        String str2 = " [[icon]] ";
        int iA08 = AbstractC18130li.A08(str, " [[icon]] ", 0, false);
        if (iA08 == -1) {
            str2 = "[[icon]]";
            iA08 = AbstractC18130li.A08(str, "[[icon]]", 0, false);
        }
        int length = str2.length() + iA08;
        if (iA08 != -1) {
            spannableString.setSpan(c58572jt, iA08, length, 18);
        }
        int i3 = (int) ((-(fApplyDimension - textView.getTextSize())) / 3.0f);
        C58582ju c58582ju = new C58582ju();
        c58582ju.A00 = i3;
        spannableString.setSpan(c58582ju, 0, iA08, 18);
        C58582ju c58582ju2 = new C58582ju();
        c58582ju2.A00 = i3;
        spannableString.setSpan(c58582ju2, length, spannableString.length(), 18);
        return spannableString;
    }

    private C58552jq A01(FbUserSession fbUserSession) {
        C4DF c4df = this.A00;
        if (c4df != null) {
            return new C58552jq((C58532jo) C1Y5.A00("com_facebook_messaging_neue_plugins_interfaces_inboxtabemptyview_InboxTabEmptyViewInterfaceSpec", "All", new Object[]{fbUserSession, getContext(), this.A01, c4df}));
        }
        Preconditions.checkNotNull(c4df);
        throw C0RU.createAndThrow();
    }

    private void A02() {
        setContentView(C01932._name_removed__res_0x7f1e05a1);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(getContext(), null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        A04(C1BN.A06(interfaceC90234Iy));
    }

    private void A03(TextView textView, CharSequence charSequence) {
        if (charSequence == null) {
            textView.setVisibility(8);
        } else {
            textView.setTextColor(this.A01.BCT());
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0320 A[Catch: all -> 0x0430, TryCatch #9 {all -> 0x0430, blocks: (B:46:0x0131, B:48:0x0137, B:53:0x0156, B:69:0x020b, B:106:0x031a, B:108:0x0320, B:110:0x0330, B:127:0x03e4, B:129:0x03ea, B:131:0x03f8, B:139:0x0407, B:140:0x040a, B:141:0x040b, B:143:0x0411, B:145:0x0421, B:111:0x0338, B:113:0x033e, B:119:0x03b2, B:125:0x03bf, B:76:0x021e, B:78:0x0226, B:79:0x022c, B:60:0x0165, B:62:0x016b, B:67:0x0203, B:73:0x0215, B:49:0x013f, B:52:0x0149, B:57:0x0161, B:130:0x03f2, B:137:0x0405, B:63:0x0173, B:65:0x01a1, B:66:0x01d1, B:71:0x0213, B:114:0x0346, B:116:0x036e, B:118:0x0380, B:123:0x03bd), top: B:167:0x0131, inners: #1, #4, #11, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0338 A[Catch: all -> 0x0430, TryCatch #9 {all -> 0x0430, blocks: (B:46:0x0131, B:48:0x0137, B:53:0x0156, B:69:0x020b, B:106:0x031a, B:108:0x0320, B:110:0x0330, B:127:0x03e4, B:129:0x03ea, B:131:0x03f8, B:139:0x0407, B:140:0x040a, B:141:0x040b, B:143:0x0411, B:145:0x0421, B:111:0x0338, B:113:0x033e, B:119:0x03b2, B:125:0x03bf, B:76:0x021e, B:78:0x0226, B:79:0x022c, B:60:0x0165, B:62:0x016b, B:67:0x0203, B:73:0x0215, B:49:0x013f, B:52:0x0149, B:57:0x0161, B:130:0x03f2, B:137:0x0405, B:63:0x0173, B:65:0x01a1, B:66:0x01d1, B:71:0x0213, B:114:0x0346, B:116:0x036e, B:118:0x0380, B:123:0x03bd), top: B:167:0x0131, inners: #1, #4, #11, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03ea A[Catch: all -> 0x0430, TRY_LEAVE, TryCatch #9 {all -> 0x0430, blocks: (B:46:0x0131, B:48:0x0137, B:53:0x0156, B:69:0x020b, B:106:0x031a, B:108:0x0320, B:110:0x0330, B:127:0x03e4, B:129:0x03ea, B:131:0x03f8, B:139:0x0407, B:140:0x040a, B:141:0x040b, B:143:0x0411, B:145:0x0421, B:111:0x0338, B:113:0x033e, B:119:0x03b2, B:125:0x03bf, B:76:0x021e, B:78:0x0226, B:79:0x022c, B:60:0x0165, B:62:0x016b, B:67:0x0203, B:73:0x0215, B:49:0x013f, B:52:0x0149, B:57:0x0161, B:130:0x03f2, B:137:0x0405, B:63:0x0173, B:65:0x01a1, B:66:0x01d1, B:71:0x0213, B:114:0x0346, B:116:0x036e, B:118:0x0380, B:123:0x03bd), top: B:167:0x0131, inners: #1, #4, #11, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x040b A[Catch: all -> 0x0430, TryCatch #9 {all -> 0x0430, blocks: (B:46:0x0131, B:48:0x0137, B:53:0x0156, B:69:0x020b, B:106:0x031a, B:108:0x0320, B:110:0x0330, B:127:0x03e4, B:129:0x03ea, B:131:0x03f8, B:139:0x0407, B:140:0x040a, B:141:0x040b, B:143:0x0411, B:145:0x0421, B:111:0x0338, B:113:0x033e, B:119:0x03b2, B:125:0x03bf, B:76:0x021e, B:78:0x0226, B:79:0x022c, B:60:0x0165, B:62:0x016b, B:67:0x0203, B:73:0x0215, B:49:0x013f, B:52:0x0149, B:57:0x0161, B:130:0x03f2, B:137:0x0405, B:63:0x0173, B:65:0x01a1, B:66:0x01d1, B:71:0x0213, B:114:0x0346, B:116:0x036e, B:118:0x0380, B:123:0x03bd), top: B:167:0x0131, inners: #1, #4, #11, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A04(FbUserSession fbUserSession) {
        long j;
        String string;
        long j2;
        long j3;
        CharSequence charSequenceA00;
        long j4;
        SpannableString spannableStringA00;
        C58542jp c58542jp;
        long j5;
        C58542jp c58542jp2;
        if (this.A00 != null) {
            setBackgroundColor(this.A01.BHB());
            TextView textView = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0fb0);
            C58542jp c58542jp3 = A01(fbUserSession).A00.A00;
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c58542jp3.A07;
            c1ye.A05("messaging.neue.inboxtabemptyview.InboxTabEmptyViewInterfaceSpec", "getTitle");
            SpannableString spannableStringA002 = null;
            try {
                if (C58542jp.A01(c58542jp3)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.nativepagereply.core.nullstate.PageInboxTabEmptyViewImplementation", "getTitle");
                    try {
                        try {
                            PageInboxTabEmptyViewImplementation pageInboxTabEmptyViewImplementation = c58542jp3.A00;
                            FbUserSession fbUserSession2 = pageInboxTabEmptyViewImplementation.A01;
                            boolean zA00 = PageInboxTabEmptyViewImplementation.A00();
                            C29131Ht c29131Ht = (C29131Ht) C273418w.A0D(pageInboxTabEmptyViewImplementation.A02);
                            if (zA00) {
                                c29131Ht.A02("empty_with_upsell");
                                ((C48707NLu) AbstractC29061Hl.A06(fbUserSession2, 132479)).A04(pageInboxTabEmptyViewImplementation.A00, CLQ.A08);
                                string = null;
                            } else {
                                c29131Ht.A02(LigerHttpResponseHandler.DEFAULT_REASON);
                                string = pageInboxTabEmptyViewImplementation.A00.getResources().getString(2132029658);
                            }
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            if (string == null) {
                                textView.setVisibility(0);
                                textView.setTypeface(C2I4.A02.A00(textView.getContext()));
                                textView.setText(string);
                                textView.setTextColor(this.A01.BCT());
                                C0AH.A0I(textView, true);
                            } else {
                                textView.setVisibility(8);
                            }
                        } catch (Exception e) {
                            throw e;
                        }
                    } finally {
                        th = th;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                        }
                        C0CT.A00(j, 820237276);
                        throw th;
                    }
                } else if (C58542jp.A02(c58542jp3)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.neue.nullstate.inboxtabemptyview.MessengerInboxTabEmptyViewImplementation", "getTitle");
                    try {
                        try {
                            Context context = c58542jp3.A04;
                            C24750yX.A0G(context, 1);
                            string = ((C1YA) C272118f.A01(67656)).A00() ? context.getString(2132029752) : context.getResources().getString(2132029750);
                            C24750yX.A0C(string);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                            if (string == null) {
                            }
                        } catch (Throwable th) {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            C0CT.A00(j, 820237276);
                            throw th;
                        }
                    } catch (Exception e2) {
                        throw e2;
                    }
                } else {
                    textView.setVisibility(8);
                }
                TextView textView2 = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0fac);
                C58542jp c58542jp4 = A01(fbUserSession).A00.A00;
                atomicInteger.getAndIncrement();
                C1YE c1ye2 = c58542jp4.A07;
                c1ye2.A05("messaging.neue.inboxtabemptyview.InboxTabEmptyViewInterfaceSpec", "getFirstDescription");
                try {
                    if (C58542jp.A01(c58542jp4)) {
                        atomicInteger.getAndIncrement();
                        c1ye2.A04("messaging.nativepagereply.core.nullstate.PageInboxTabEmptyViewImplementation", "getFirstDescription");
                        try {
                            try {
                                charSequenceA00 = PageInboxTabEmptyViewImplementation.A00() ? null : c58542jp4.A00.A00.getResources().getString(2132029657);
                                j4 = c1ye2.A00;
                                if (Systrace.A0F(j4)) {
                                    C0CT.A00(j4, 820237276);
                                }
                            } catch (Exception e3) {
                                throw e3;
                            }
                        } finally {
                            th = th;
                            j3 = c1ye2.A00;
                            if (!Systrace.A0F(j3)) {
                            }
                            C0CT.A00(j3, 820237276);
                            throw th;
                        }
                    } else if (C58542jp.A02(c58542jp4)) {
                        try {
                            atomicInteger.getAndIncrement();
                            c1ye2.A04("messaging.neue.nullstate.inboxtabemptyview.MessengerInboxTabEmptyViewImplementation", "getFirstDescription");
                            try {
                                MessengerInboxTabEmptyViewImplementation messengerInboxTabEmptyViewImplementation = c58542jp4.A01;
                                Context context2 = c58542jp4.A04;
                                MigColorScheme migColorScheme = c58542jp4.A08;
                                C4DF c4df = c58542jp4.A06;
                                FbUserSession fbUserSession3 = c58542jp4.A05;
                                C24750yX.A0G(context2, 0);
                                C24750yX.A0G(migColorScheme, 1);
                                C24750yX.A0G(c4df, 2);
                                C24750yX.A0G(textView2, 3);
                                C24750yX.A0G(fbUserSession3, 4);
                                if (((C1YA) messengerInboxTabEmptyViewImplementation.A01.A00.get()).A00()) {
                                    C3N9 c3n9 = new C3N9(fbUserSession3, context2, 0);
                                    textView2.setOnClickListener(c3n9);
                                    C0DK c0dk = new C0DK(C18N.A0F(context2));
                                    c0dk.A02(2132029747);
                                    c0dk.A06(new EOG(context2, c3n9, migColorScheme), "[[reachability-settings-link]]", context2.getString(2132031392), 33);
                                    charSequenceA00 = c0dk.A00();
                                } else {
                                    String string2 = context2.getString(2132029751);
                                    C24750yX.A0C(string2);
                                    Drawable drawableA0B = ((C45761zk) messengerInboxTabEmptyViewImplementation.A02.A00.get()).A0B(EnumC34131dQ.A5V, EnumC45771zl.SIZE_32, migColorScheme.BCP());
                                    C2KC.A01(textView2, C0RG.A01);
                                    textView2.setOnClickListener(new C3N6(c4df, 3));
                                    charSequenceA00 = A00(context2, drawableA0B, textView2, string2);
                                }
                                j4 = c1ye2.A00;
                                if (Systrace.A0F(j4)) {
                                    C0CT.A00(j4, 820237276);
                                }
                            } catch (Exception e4) {
                                throw e4;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            j3 = c1ye2.A00;
                            if (!Systrace.A0F(j3)) {
                                throw th;
                            }
                            C0CT.A00(j3, 820237276);
                            throw th;
                        }
                    } else {
                        c1ye2.A00();
                        charSequenceA00 = null;
                    }
                    A03(textView2, charSequenceA00);
                    TextView textView3 = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0fad);
                    C58542jp c58542jp5 = A01(fbUserSession).A00.A00;
                    atomicInteger.getAndIncrement();
                    c1ye2 = c58542jp5.A07;
                    c1ye2.A05("messaging.neue.inboxtabemptyview.InboxTabEmptyViewInterfaceSpec", "getSecondDescription");
                    if (!C58542jp.A01(c58542jp5)) {
                        if (C58542jp.A02(c58542jp5)) {
                            atomicInteger.getAndIncrement();
                            c1ye2.A04("messaging.neue.nullstate.inboxtabemptyview.MessengerInboxTabEmptyViewImplementation", "getSecondDescription");
                            try {
                                try {
                                    MessengerInboxTabEmptyViewImplementation messengerInboxTabEmptyViewImplementation2 = c58542jp5.A01;
                                    Context context3 = c58542jp5.A04;
                                    MigColorScheme migColorScheme2 = c58542jp5.A08;
                                    C4DF c4df2 = c58542jp5.A06;
                                    C24750yX.A0G(context3, 0);
                                    C24750yX.A0G(migColorScheme2, 1);
                                    C24750yX.A0G(c4df2, 2);
                                    C24750yX.A0G(textView3, 3);
                                    if (((C1YA) messengerInboxTabEmptyViewImplementation2.A01.A00.get()).A00() || !((C34851ep) messengerInboxTabEmptyViewImplementation2.A05.getValue()).A00.contains(EnumC34711eb.A0F)) {
                                        spannableStringA00 = null;
                                    } else {
                                        String strA0t = C18N.A0t(context3, 2132029748);
                                        Drawable drawableA0A = ((C45761zk) C273418w.A0D(messengerInboxTabEmptyViewImplementation2.A02)).A0A(EnumC34131dQ.A3d, migColorScheme2.BCP());
                                        C2KC.A01(textView3, C0RG.A01);
                                        textView3.setOnClickListener(new C3N6(c4df2, 4));
                                        C24750yX.A0F(drawableA0A);
                                        spannableStringA00 = A00(context3, drawableA0A, textView3, strA0t);
                                    }
                                    long j6 = c1ye2.A00;
                                    if (Systrace.A0F(j6)) {
                                        C0CT.A00(j6, 820237276);
                                    }
                                } finally {
                                    C18P.A18(c1ye2);
                                }
                            } catch (Exception e5) {
                                throw e5;
                            }
                        }
                        A03(textView3, spannableStringA00);
                        TextView textView4 = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0fae);
                        c58542jp = A01(fbUserSession).A00.A00;
                        atomicInteger.getAndIncrement();
                        c1ye2 = c58542jp.A07;
                        c1ye2.A05("messaging.neue.inboxtabemptyview.InboxTabEmptyViewInterfaceSpec", "getThirdDescription");
                        if (!C58542jp.A01(c58542jp)) {
                            atomicInteger.getAndIncrement();
                            c1ye2.A04("messaging.nativepagereply.core.nullstate.PageInboxTabEmptyViewImplementation", "getThirdDescription");
                            if (zA0F) {
                                C0CT.A00(j5, 820237276);
                            }
                        } else if (C58542jp.A02(c58542jp)) {
                            atomicInteger.getAndIncrement();
                            c1ye2.A04("messaging.neue.nullstate.inboxtabemptyview.MessengerInboxTabEmptyViewImplementation", "getThirdDescription");
                            try {
                                try {
                                    MessengerInboxTabEmptyViewImplementation messengerInboxTabEmptyViewImplementation3 = c58542jp.A01;
                                    Context context4 = c58542jp.A04;
                                    MigColorScheme migColorScheme3 = c58542jp.A08;
                                    C4DF c4df3 = c58542jp.A06;
                                    C24750yX.A0G(context4, 0);
                                    C24750yX.A0G(migColorScheme3, 1);
                                    C24750yX.A0G(c4df3, 2);
                                    C24750yX.A0G(textView4, 3);
                                    if (((MontageTabGatingUtil) messengerInboxTabEmptyViewImplementation3.A03.A00.get()).A02() && ((C34851ep) messengerInboxTabEmptyViewImplementation3.A05.getValue()).A00.contains(EnumC34711eb.A0C)) {
                                        String string3 = context4.getString(2132029753);
                                        C24750yX.A0C(string3);
                                        Drawable drawableA0B2 = ((C45761zk) messengerInboxTabEmptyViewImplementation3.A02.A00.get()).A0B(EnumC34131dQ.A7H, EnumC45771zl.SIZE_32, migColorScheme3.BCP());
                                        C2KC.A01(textView4, C0RG.A01);
                                        textView4.setOnClickListener(new C3N6(c4df3, 5));
                                        spannableStringA002 = A00(context4, drawableA0B2, textView4, string3);
                                    }
                                    j5 = c1ye2.A00;
                                    if (Systrace.A0F(j5)) {
                                        C0CT.A00(j5, 820237276);
                                    }
                                } finally {
                                    C18P.A18(c1ye2);
                                }
                            } catch (Exception e6) {
                                throw e6;
                            }
                        }
                        c1ye2.A00();
                        A03(textView4, spannableStringA002);
                        LithoView lithoView = (LithoView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0faf);
                        c58542jp2 = A01(fbUserSession).A00.A00;
                        atomicInteger.getAndIncrement();
                        c1ye = c58542jp2.A07;
                        c1ye.A05("messaging.neue.inboxtabemptyview.InboxTabEmptyViewInterfaceSpec", "getNuxView");
                        if (!C58542jp.A01(c58542jp2)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.nativepagereply.core.nullstate.PageInboxTabEmptyViewImplementation", "getNuxView");
                            try {
                                try {
                                    C24114BaZ c24114BaZA01 = c58542jp2.A00.A01();
                                    if (c24114BaZA01 != null) {
                                        lithoView.A10(c24114BaZA01);
                                        return;
                                    }
                                } catch (Exception e7) {
                                    throw e7;
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        } else if (C58542jp.A02(c58542jp2)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04("messaging.neue.nullstate.inboxtabemptyview.MessengerInboxTabEmptyViewImplementation", "getNuxView");
                            long j7 = c1ye.A00;
                            if (Systrace.A0F(j7)) {
                                C0CT.A00(j7, 820237276);
                            }
                        }
                        lithoView.setVisibility(8);
                    }
                    atomicInteger.getAndIncrement();
                    c1ye2.A04("messaging.nativepagereply.core.nullstate.PageInboxTabEmptyViewImplementation", "getSecondDescription");
                    c1ye2.A00();
                    spannableStringA00 = null;
                    A03(textView3, spannableStringA00);
                    TextView textView42 = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0fae);
                    c58542jp = A01(fbUserSession).A00.A00;
                    atomicInteger.getAndIncrement();
                    c1ye2 = c58542jp.A07;
                    c1ye2.A05("messaging.neue.inboxtabemptyview.InboxTabEmptyViewInterfaceSpec", "getThirdDescription");
                    if (!C58542jp.A01(c58542jp)) {
                    }
                    c1ye2.A00();
                    A03(textView42, spannableStringA002);
                    LithoView lithoView2 = (LithoView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0faf);
                    c58542jp2 = A01(fbUserSession).A00.A00;
                    atomicInteger.getAndIncrement();
                    c1ye = c58542jp2.A07;
                    c1ye.A05("messaging.neue.inboxtabemptyview.InboxTabEmptyViewInterfaceSpec", "getNuxView");
                    if (!C58542jp.A01(c58542jp2)) {
                    }
                    lithoView2.setVisibility(8);
                } finally {
                    c1ye2.A00();
                }
            } finally {
                c1ye.A00();
            }
        }
    }

    public void A05(MigColorScheme migColorScheme) {
        if (Objects.equal(this.A01, migColorScheme)) {
            return;
        }
        this.A01 = migColorScheme;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(getContext(), null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        A04(C1BN.A06(interfaceC90234Iy));
    }

    public RecentsTabEmptyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A01 = LightColorScheme.A00();
        A02();
    }

    public RecentsTabEmptyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A01 = LightColorScheme.A00();
        A02();
    }
}
