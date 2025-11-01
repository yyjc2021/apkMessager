package p000X;

import android.content.res.Resources;
import android.net.Uri;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.MediaSubscriptionManageInfoProperties;
import com.facebook.messaging.model.messages.Message;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IYM extends AbstractC39236Ik6 implements InterfaceC164317lx, CallerContextable {
    public static final CallerContext A0A = CallerContext.A06(IYM.class);
    public static final String __redex_internal_original_name = "AdminMessageMediaSubscriptionManageView";
    public View A00;
    public View A01;
    public View A02;
    public FbDraweeView A03;
    public C34411GQb A04;
    public JYJ A05;
    public C181488gO A06;
    public BetterTextView A07;
    public BetterTextView A08;
    public BetterTextView A09;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0077  */
    @Override // p000X.InterfaceC164317lx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AC1(C181488gO c181488gO) {
        MediaSubscriptionManageInfoProperties mediaSubscriptionManageInfoProperties;
        ImmutableList immutableList;
        Uri uriA04;
        GenericAdminMessageExtensibleData genericAdminMessageExtensibleData;
        C24750yX.A0G(c181488gO, 0);
        this.A06 = c181488gO;
        this.A05 = null;
        Message message = c181488gO.A03;
        C24750yX.A0B(message);
        GenericAdminMessageInfo genericAdminMessageInfo = message.A0D;
        if (genericAdminMessageInfo == null) {
            BetterTextView betterTextView = this.A07;
            if (betterTextView != null) {
                betterTextView.setText(message.A0F().A00);
            }
            if (genericAdminMessageInfo == null) {
                mediaSubscriptionManageInfoProperties = null;
            } else {
                genericAdminMessageExtensibleData = genericAdminMessageInfo.A03;
                if (genericAdminMessageExtensibleData == null) {
                    genericAdminMessageExtensibleData = null;
                }
                mediaSubscriptionManageInfoProperties = (MediaSubscriptionManageInfoProperties) genericAdminMessageExtensibleData;
            }
        } else {
            GenericAdminMessageExtensibleData genericAdminMessageExtensibleData2 = genericAdminMessageInfo.A03;
            if (genericAdminMessageExtensibleData2 == null) {
                genericAdminMessageExtensibleData2 = null;
            }
            MediaSubscriptionManageInfoProperties mediaSubscriptionManageInfoProperties2 = (MediaSubscriptionManageInfoProperties) genericAdminMessageExtensibleData2;
            if (mediaSubscriptionManageInfoProperties2 != null) {
                String str = mediaSubscriptionManageInfoProperties2.A01;
                if (!Platform.stringIsNullOrEmpty(str)) {
                    Resources resources = getResources();
                    InterfaceC187048r6 interfaceC187048r6 = super.A00.A00;
                    String str2 = message.A0F().A00;
                    if (str2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (str == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    SpannableString spannableStringA00 = JFO.A00(resources, interfaceC187048r6, null, Integer.valueOf(interfaceC187048r6 != null ? interfaceC187048r6.BOV() : -16089857), str2, str, false);
                    BetterTextView betterTextView2 = this.A07;
                    if (betterTextView2 != null) {
                        betterTextView2.setText(spannableStringA00);
                        AbstractC36439HSu.A1E(betterTextView2);
                        K07.A01(betterTextView2, this, 1);
                    }
                }
                genericAdminMessageExtensibleData = genericAdminMessageInfo.A03;
                if (genericAdminMessageExtensibleData == null) {
                }
                mediaSubscriptionManageInfoProperties = (MediaSubscriptionManageInfoProperties) genericAdminMessageExtensibleData;
            }
        }
        int i = 8;
        if (mediaSubscriptionManageInfoProperties != null) {
            String str3 = mediaSubscriptionManageInfoProperties.A03;
            if (!Platform.stringIsNullOrEmpty(str3)) {
                String str4 = mediaSubscriptionManageInfoProperties.A04;
                if (!Platform.stringIsNullOrEmpty(str4)) {
                    C24750yX.A0F(str4);
                    try {
                        uriA04 = C0C4.A04(str4);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    if (uriA04 != null) {
                        BetterTextView betterTextView3 = this.A09;
                        C24750yX.A0F(betterTextView3);
                        betterTextView3.setText(str3);
                        BetterTextView betterTextView4 = this.A09;
                        C24750yX.A0F(betterTextView4);
                        i = 0;
                        betterTextView4.setVisibility(0);
                        FbDraweeView fbDraweeView = this.A03;
                        C24750yX.A0F(fbDraweeView);
                        fbDraweeView.A08(uriA04, A0A);
                    } else {
                        BetterTextView betterTextView5 = this.A09;
                        C24750yX.A0F(betterTextView5);
                        betterTextView5.setVisibility(8);
                    }
                }
            }
        }
        FbDraweeView fbDraweeView2 = this.A03;
        C24750yX.A0F(fbDraweeView2);
        fbDraweeView2.setVisibility(i);
        FbUserSession fbUserSessionA0H = AbstractC36439HSu.A0H(this);
        BetterTextView betterTextView6 = this.A08;
        if (betterTextView6 != null) {
            if (mediaSubscriptionManageInfoProperties != null && (immutableList = mediaSubscriptionManageInfoProperties.A00) != null) {
                if (immutableList.isEmpty()) {
                    betterTextView6.setVisibility(8);
                    return;
                }
                CallToAction callToAction = (CallToAction) immutableList.get(0);
                if (callToAction != null) {
                    betterTextView6.setVisibility(0);
                    betterTextView6.setText(callToAction.A0I);
                    betterTextView6.setEnabled(!callToAction.A0J);
                    betterTextView6.setOnClickListener(new ViewOnClickListenerC42241Jzy(8, fbUserSessionA0H, this, message, callToAction));
                    return;
                }
            }
            throw AnonymousClass001.A0O();
        }
    }

    @Override // p000X.InterfaceC164317lx
    public void D0n(C6TN c6tn) {
    }

    @Override // p000X.InterfaceC164317lx
    public void D5T(InterfaceC187048r6 interfaceC187048r6) {
        C24750yX.A0G(interfaceC187048r6, 0);
        super.A00.A02(interfaceC187048r6);
    }

    @Override // p000X.HTS, android.view.View
    public void onMeasure(int i, int i2) {
        ViewGroup.LayoutParams layoutParams;
        if (this.A05 != null || this.A06 == null) {
            super.onMeasure(i, i2);
            return;
        }
        View view = this.A02;
        ViewGroup.LayoutParams layoutParams2 = view != null ? view.getLayoutParams() : null;
        if (layoutParams2 != null) {
            layoutParams2.height = -2;
        }
        View view2 = this.A02;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        View view3 = this.A00;
        if (view3 != null && (layoutParams = view3.getLayoutParams()) != null) {
            layoutParams.height = -2;
        }
        View view4 = this.A00;
        if (view4 != null) {
            view4.setVisibility(0);
        }
        super.onMeasure(i, i2);
        View view5 = this.A02;
        C24750yX.A0F(view5);
        int measuredHeight = view5.getMeasuredHeight();
        View view6 = this.A00;
        C24750yX.A0F(view6);
        int measuredHeight2 = view6.getMeasuredHeight();
        View view7 = this.A02;
        if (view7 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        View view8 = this.A00;
        if (view8 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        View view9 = this.A01;
        if (view9 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        JYJ jyj = new JYJ();
        jyj.A05 = view9;
        jyj.A06 = view7;
        jyj.A04 = view8;
        jyj.A07 = null;
        jyj.A08 = null;
        jyj.A03 = measuredHeight;
        jyj.A02 = measuredHeight2;
        jyj.A01 = 0.0f;
        jyj.A00 = 0.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = jyj;
        C181488gO c181488gO = this.A06;
        C24750yX.A0F(c181488gO);
        jyj.A02(c181488gO.A06.A03());
        super.onMeasure(i, i2);
    }
}
