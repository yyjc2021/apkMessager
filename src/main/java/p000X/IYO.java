package p000X;

import android.content.res.Resources;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.InstantGameInfoProperties;
import com.facebook.messaging.model.messages.Message;
import com.facebook.orca.R;

/* loaded from: classes8.dex */
public final class IYO extends AbstractC39236Ik6 implements InterfaceC164317lx, InterfaceC162927jc, CallerContextable, InterfaceC44107KrD {
    public static final CallerContext A0N = CallerContext.A06(IYO.class);
    public static final String __redex_internal_original_name = "PlatformAdminMessageGameUpdate";
    public View.OnClickListener A00;
    public View.OnClickListener A01;
    public View A02;
    public View A03;
    public View A04;
    public View A05;
    public ViewStub A06;
    public TextView A07;
    public TextView A08;
    public TextView A09;
    public TextView A0A;
    public FbUserSession A0B;
    public C1D3 A0C;
    public FbDraweeView A0D;
    public FbDraweeView A0E;
    public C273418w A0F;
    public C33756FvA A0G;
    public C32737FaW A0H;
    public C40681JNy A0I;
    public C40225J5o A0J;
    public C181488gO A0K;
    public C43961wV A0L;
    public C6TN A0M;

    public static final InstantGameInfoProperties A00(IYO iyo) {
        Message message;
        GenericAdminMessageInfo genericAdminMessageInfo;
        C181488gO c181488gO = iyo.A0K;
        if (c181488gO == null || (message = c181488gO.A03) == null || (genericAdminMessageInfo = message.A0D) == null) {
            return null;
        }
        GenericAdminMessageExtensibleData genericAdminMessageExtensibleData = genericAdminMessageInfo.A03;
        if (genericAdminMessageExtensibleData == null) {
            genericAdminMessageExtensibleData = null;
        }
        return (InstantGameInfoProperties) genericAdminMessageExtensibleData;
    }

    private final void A01(InstantGameInfoProperties instantGameInfoProperties) throws Resources.NotFoundException {
        if (instantGameInfoProperties == null) {
            return;
        }
        String str = instantGameInfoProperties.A09;
        String str2 = instantGameInfoProperties.A08;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String str3 = instantGameInfoProperties.A03;
        spannableStringBuilder.append((CharSequence) str3);
        Object objA06 = AbstractC29061Hl.A06(this.A0B, 114981);
        C06D.A02(objA06);
        String string = getResources().getString(((C40257J6u) objA06).A00() ? 2132018086 : 2132018084);
        C24750yX.A0F(string);
        spannableStringBuilder.append((CharSequence) " ");
        spannableStringBuilder.append((CharSequence) string);
        spannableStringBuilder.setSpan(new C37176Hju(this, 3), str3.length() + 1, spannableStringBuilder.length(), 33);
        FbDraweeView fbDraweeView = this.A0D;
        C06D.A02(str2);
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str2);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        fbDraweeView.A08(uriA04, A0N);
        this.A08.setText(str);
        this.A07.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        this.A04.setOnClickListener(this.A01);
    }

    public static final void A02(InstantGameInfoProperties instantGameInfoProperties, IYO iyo) {
        FbDraweeView fbDraweeView;
        if (instantGameInfoProperties != null) {
            if (iyo.A03 == null) {
                View viewInflate = iyo.A06.inflate();
                iyo.A0E = (FbDraweeView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b11b3);
                iyo.A0A = ECF.A0D(viewInflate, R.id._name_removed__res_0x7f0b11b5);
                iyo.A09 = ECF.A0D(viewInflate, R.id._name_removed__res_0x7f0b11b7);
                iyo.A03 = viewInflate;
            }
            String str = instantGameInfoProperties.A06;
            String str2 = instantGameInfoProperties.A07;
            String str3 = instantGameInfoProperties.A04;
            if (str != null && (fbDraweeView = iyo.A0E) != null) {
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(str);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                fbDraweeView.A08(uriA04, A0N);
            }
            TextView textView = iyo.A0A;
            if (textView != null) {
                textView.setText(str2);
            }
            TextView textView2 = iyo.A09;
            if (textView2 != null) {
                int iA00 = ECI.A00(AbstractC93734aB.A0B(iyo), R.attr._name_removed__res_0x7f040a24);
                InterfaceC187048r6 interfaceC187048r6 = ((AbstractC39236Ik6) iyo).A00.A00;
                if (interfaceC187048r6 != null) {
                    iA00 = interfaceC187048r6.BOV();
                }
                textView2.setTextColor(iA00);
            }
            TextView textView3 = iyo.A09;
            if (textView3 != null) {
                C06D.A02(str3);
                C24750yX.A0C(str3);
                String upperCase = str3.toUpperCase(iyo.A0C.A04());
                C24750yX.A0C(upperCase);
                textView3.setText(upperCase);
            }
            View view = iyo.A03;
            if (view != null) {
                view.setOnClickListener(iyo.A00);
            }
        }
    }

    public static final void A03(IYO iyo) throws Resources.NotFoundException {
        boolean zA03;
        Object objA06 = AbstractC29061Hl.A06(iyo.A0B, 114981);
        C06D.A02(objA06);
        if (((C40257J6u) objA06).A00()) {
            C181488gO c181488gO = iyo.A0K;
            if (c181488gO == null) {
                return;
            }
            zA03 = c181488gO.A06.A03();
            InstantGameInfoProperties instantGameInfoPropertiesA00 = A00(iyo);
            iyo.A01(instantGameInfoPropertiesA00);
            if (zA03) {
                A02(instantGameInfoPropertiesA00, iyo);
            }
        } else {
            iyo.A01(A00(iyo));
            zA03 = false;
        }
        TextView textView = iyo.A07;
        if (zA03) {
            textView.setVisibility(8);
            iyo.A02.setVisibility(0);
            View view = iyo.A03;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        textView.setVisibility(0);
        iyo.A02.setVisibility(8);
        View view2 = iyo.A03;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        C43961wV c43961wV = iyo.A0L;
        if (c43961wV.A06()) {
            c43961wV.A03();
        }
    }

    public static final void A04(IYO iyo) {
        C181488gO c181488gO;
        C6TN c6tn = iyo.A0M;
        if (c6tn == null || (c181488gO = iyo.A0K) == null) {
            return;
        }
        Message message = c181488gO.A03;
        C24750yX.A0G(message, 1);
        InterfaceC22325Ajm interfaceC22325Ajm = c6tn.A00.A02;
        if (interfaceC22325Ajm != null) {
            interfaceC22325Ajm.C9g(message);
        }
        C208969wT c208969wT = (C208969wT) C273418w.A0D(iyo.A0F);
        FbUserSession fbUserSession = iyo.A0B;
        C181488gO c181488gO2 = iyo.A0K;
        C06D.A02(c181488gO2);
        Message message2 = c181488gO2.A03;
        C24750yX.A0B(message2);
        c208969wT.A01(fbUserSession, message2);
    }

    @Override // p000X.InterfaceC164317lx
    public void AC1(C181488gO c181488gO) throws Resources.NotFoundException {
        GenericAdminMessageInfo genericAdminMessageInfo;
        C24750yX.A0G(c181488gO, 0);
        C181488gO c181488gO2 = this.A0K;
        if (c181488gO2 == null || !c181488gO.equals(c181488gO2)) {
            this.A0K = c181488gO;
            Message message = c181488gO.A03;
            if (message == null || (genericAdminMessageInfo = message.A0D) == null || genericAdminMessageInfo.A03 == null) {
                return;
            }
            A03(this);
        }
    }

    @Override // p000X.InterfaceC162927jc
    public /* bridge */ /* synthetic */ C181488gO AiX() {
        return this.A0K;
    }

    @Override // p000X.InterfaceC164317lx
    public void D0n(C6TN c6tn) {
        C24750yX.A0G(c6tn, 0);
        this.A0M = c6tn;
    }

    @Override // p000X.InterfaceC164317lx
    public void D5T(InterfaceC187048r6 interfaceC187048r6) {
        C24750yX.A0G(interfaceC187048r6, 0);
        super.A00.A02(interfaceC187048r6);
    }
}
