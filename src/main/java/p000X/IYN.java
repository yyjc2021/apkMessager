package p000X;

import android.content.res.Resources;
import android.net.Uri;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.AutoMeasureLinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.messages.InstantGameInfoProperties;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.orca.R$style.C01942;
import com.facebook.secure.secrettypes.SecretString;
import com.facebook.widget.recyclerview.BetterRecyclerView;
import com.facebook.widget.recyclerview.ContentWrappingLinearLayoutManager;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import java.util.Collection;

/* loaded from: classes8.dex */
public final class IYN extends AbstractC39236Ik6 implements InterfaceC164317lx, CallerContextable {
    public static final CallerContext A0L = CallerContext.A06(IYN.class);
    public static final String __redex_internal_original_name = "AdminMessageGameUpdate";
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public View A04;
    public View A05;
    public View A06;
    public FbUserSession A07;
    public FbDraweeView A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C6TN A0D;
    public JYJ A0E;
    public C181488gO A0F;
    public BetterRecyclerView A0G;
    public BetterTextView A0H;
    public BetterTextView A0I;
    public BetterTextView A0J;
    public BetterTextView A0K;

    public static final void A00(IYN iyn) {
        Message message;
        ParticipantInfo participantInfo;
        C181488gO c181488gO = iyn.A0F;
        String str = (c181488gO == null || (message = c181488gO.A03) == null || (participantInfo = message.A0L) == null) ? null : participantInfo.A0G.f3830id;
        C06D.A02(str);
        C24750yX.A0C(str);
        C273418w c273418w = iyn.A0B;
        C06D.A02(c273418w);
        C0M4 c0m4 = c273418w.A00;
        C37515HsA c37515HsA = (C37515HsA) c0m4.get();
        int size = c37515HsA.A03.size();
        for (int i = 0; i < size; i++) {
            if (str.equals(((C40212J5a) c37515HsA.A03.get(i)).A01)) {
                if (i < 0 || i > 99) {
                    return;
                }
                int i2 = C18O.A08(iyn.getContext()).widthPixels - ((C37515HsA) c0m4.get()).A00;
                BetterRecyclerView betterRecyclerView = iyn.A0G;
                C24750yX.A0F(betterRecyclerView);
                int iRound = Math.round(i2 / 2);
                if (betterRecyclerView.A0c) {
                    return;
                }
                betterRecyclerView.A0t();
                Object obj = ((RecyclerView) betterRecyclerView).A0K;
                if (obj == null) {
                    C18960nH.A0E("BetterRecyclerView", "Cannot scroll to position without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                    return;
                } else {
                    if (!(obj instanceof C4D2)) {
                        throw C18N.A0k();
                    }
                    ((C4D2) obj).CuE(i, iRound);
                    return;
                }
            }
        }
    }

    public static final void A01(IYN iyn) {
        InterfaceC187048r6 interfaceC187048r6 = ((AbstractC39236Ik6) iyn).A00.A00;
        if (interfaceC187048r6 != null) {
            BetterTextView betterTextView = iyn.A0I;
            if (betterTextView != null) {
                betterTextView.setTextColor(interfaceC187048r6.BOW());
            }
            BetterTextView betterTextView2 = iyn.A0K;
            if (betterTextView2 != null) {
                betterTextView2.setTextColor(interfaceC187048r6.BOV());
            }
            C273418w c273418w = iyn.A0B;
            C06D.A02(c273418w);
            ((C37515HsA) C273418w.A0D(c273418w)).A01 = interfaceC187048r6.BOV();
            BetterTextView betterTextView3 = iyn.A0J;
            if (betterTextView3 != null) {
                betterTextView3.setTextColor(interfaceC187048r6.BOW());
            }
        }
    }

    @Override // p000X.InterfaceC164317lx
    public void AC1(C181488gO c181488gO) {
        GenericAdminMessageExtensibleData genericAdminMessageExtensibleData;
        C181488gO c181488gO2;
        Message message;
        GenericAdminMessageInfo genericAdminMessageInfo;
        GenericAdminMessageExtensibleData genericAdminMessageExtensibleData2;
        FbDraweeView fbDraweeView;
        Message message2;
        SecretString secretStringA0F;
        Message message3;
        GenericAdminMessageInfo genericAdminMessageInfo2;
        C24750yX.A0G(c181488gO, 0);
        if (c181488gO.equals(this.A0F)) {
            return;
        }
        this.A0F = c181488gO;
        FbUserSession fbUserSession = this.A07;
        C06D.A02(fbUserSession);
        C24750yX.A0C(fbUserSession);
        if (!((C40257J6u) AbstractC29061Hl.A06(fbUserSession, 114981)).A00() || (c181488gO2 = this.A0F) == null || (message = c181488gO2.A03) == null || (genericAdminMessageInfo = message.A0D) == null || genericAdminMessageInfo.A03 == null) {
            FbUserSession fbUserSession2 = this.A07;
            C06D.A02(fbUserSession2);
            C24750yX.A0C(fbUserSession2);
            BetterTextView betterTextView = this.A0I;
            C06D.A02(betterTextView);
            betterTextView.setTextAppearance(getContext(), C01942._name_removed__res_0x7f1f0013);
            View view = this.A06;
            C06D.A02(view);
            view.setVisibility(8);
            View view2 = this.A04;
            C06D.A02(view2);
            view2.setVisibility(8);
            BetterTextView betterTextView2 = this.A0J;
            C06D.A02(betterTextView2);
            betterTextView2.setVisibility(8);
            BetterTextView betterTextView3 = this.A0I;
            C06D.A02(betterTextView3);
            betterTextView3.setVisibility(0);
            A01(this);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Resources resourcesA08 = AbstractC165607oQ.A08(this);
            C0DK c0dk = new C0DK(resourcesA08, spannableStringBuilder);
            C181488gO c181488gO3 = this.A0F;
            C06D.A02(c181488gO3);
            Message message4 = c181488gO3.A03;
            C24750yX.A0B(message4);
            c0dk.A03(message4.A0F().A00);
            GenericAdminMessageInfo genericAdminMessageInfo3 = message4.A0D;
            Integer numA00 = null;
            numA00 = null;
            if (genericAdminMessageInfo3 != null && (genericAdminMessageExtensibleData = genericAdminMessageInfo3.A03) != null) {
                InstantGameInfoProperties instantGameInfoProperties = (InstantGameInfoProperties) genericAdminMessageExtensibleData;
                numA00 = C7U6.A00(instantGameInfoProperties != null ? instantGameInfoProperties.A0B : null);
            }
            if (C0RG.A01 == numA00) {
                SpannableString spannableStringA0d = AbstractC36435HSq.A0d(resourcesA08.getString(2132018085));
                AbstractC36440HSv.A0v(spannableStringA0d, new C37178Hjw(4, message4, this, fbUserSession2));
                c0dk.A03(" ");
                c0dk.A03(spannableStringA0d);
                BetterTextView betterTextView4 = this.A0I;
                if (betterTextView4 != null) {
                    AbstractC36439HSu.A1E(betterTextView4);
                }
            }
            BetterTextView betterTextView5 = this.A0I;
            if (betterTextView5 != null) {
                betterTextView5.setText(c0dk.A00());
                return;
            }
            return;
        }
        FbUserSession fbUserSession3 = this.A07;
        C06D.A02(fbUserSession3);
        C24750yX.A0C(fbUserSession3);
        C181488gO c181488gO4 = this.A0F;
        C06D.A02(c181488gO4);
        boolean zA03 = c181488gO4.A06.A03();
        JYJ jyj = this.A0E;
        if (jyj != null) {
            jyj.A02(zA03);
        }
        C181488gO c181488gO5 = this.A0F;
        if (c181488gO5 == null || (message3 = c181488gO5.A03) == null || (genericAdminMessageInfo2 = message3.A0D) == null) {
            genericAdminMessageExtensibleData2 = null;
        } else {
            genericAdminMessageExtensibleData2 = genericAdminMessageInfo2.A03;
            if (genericAdminMessageExtensibleData2 == null) {
                genericAdminMessageExtensibleData2 = null;
            }
        }
        C06D.A02(genericAdminMessageExtensibleData2);
        C24750yX.A0C(genericAdminMessageExtensibleData2);
        InstantGameInfoProperties instantGameInfoProperties2 = (InstantGameInfoProperties) genericAdminMessageExtensibleData2;
        C181488gO c181488gO6 = this.A0F;
        String str = (c181488gO6 == null || (message2 = c181488gO6.A03) == null || (secretStringA0F = message2.A0F()) == null) ? null : secretStringA0F.A00;
        C06D.A02(str);
        C24750yX.A0C(str);
        C06D.A02(instantGameInfoProperties2);
        String str2 = instantGameInfoProperties2.A03;
        if (Platform.stringIsNullOrEmpty(str2)) {
            str2 = str;
        }
        String str3 = instantGameInfoProperties2.A07;
        if (!Platform.stringIsNullOrEmpty(str3)) {
            str = str3;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        C06D.A02(str2);
        spannableStringBuilder2.append((CharSequence) str2);
        spannableStringBuilder2.append((CharSequence) " ");
        Resources resourcesA082 = AbstractC165607oQ.A08(this);
        C0DK c0dk2 = new C0DK(resourcesA082, spannableStringBuilder2);
        SpannableString spannableStringA0d2 = AbstractC36435HSq.A0d(resourcesA082.getString(2132018086));
        AbstractC36440HSv.A0v(spannableStringA0d2, new C37176Hju(this, 2));
        c0dk2.A03(spannableStringA0d2);
        BetterTextView betterTextView6 = this.A0I;
        if (betterTextView6 != null) {
            betterTextView6.setText(spannableStringBuilder2, TextView.BufferType.SPANNABLE);
            betterTextView6.setContentDescription(spannableStringBuilder2);
            AbstractC36435HSq.A1S(betterTextView6);
        }
        BetterTextView betterTextView7 = this.A0J;
        if (betterTextView7 != null) {
            C273418w c273418w = this.A09;
            C06D.A02(c273418w);
            InterfaceC77103i2 interfaceC77103i2A0y = AbstractC165627oS.A0y(c273418w);
            BetterTextView betterTextView8 = this.A0J;
            C24750yX.A0F(betterTextView8);
            betterTextView7.setText(interfaceC77103i2A0y.BjE(str, betterTextView8.getTextSize()));
        }
        View view3 = this.A05;
        if (view3 != null) {
            K07.A01(view3, this, 0);
        }
        BetterTextView betterTextView9 = this.A0K;
        if (betterTextView9 != null) {
            betterTextView9.setText(2132018085);
            AbstractC36435HSq.A1S(betterTextView9);
            K0A.A02(betterTextView9, this, fbUserSession3, 51);
        }
        BetterTextView betterTextView10 = this.A0H;
        if (betterTextView10 != null) {
            betterTextView10.setText(instantGameInfoProperties2.A09);
        }
        String str4 = instantGameInfoProperties2.A08;
        if (!Platform.stringIsNullOrEmpty(str4) && (fbDraweeView = this.A08) != null) {
            C06D.A02(str4);
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(str4);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            fbDraweeView.A08(uriA04, A0L);
        }
        ImmutableList immutableList = instantGameInfoProperties2.A02;
        if (immutableList == null && (immutableList = instantGameInfoProperties2.A01) == null) {
            BetterRecyclerView betterRecyclerView = this.A0G;
            C24750yX.A0F(betterRecyclerView);
            betterRecyclerView.A19(null);
        } else {
            C273418w c273418w2 = this.A0B;
            C06D.A02(c273418w2);
            C0M4 c0m4 = c273418w2.A00;
            C37515HsA c37515HsA = (C37515HsA) c0m4.get();
            C181488gO c181488gO7 = this.A0F;
            C24750yX.A0F(c181488gO7);
            ParticipantInfo participantInfo = c181488gO7.A03.A0L;
            C06D.A02(participantInfo);
            c37515HsA.A02 = participantInfo.A0G.f3830id;
            C37515HsA c37515HsA2 = (C37515HsA) c0m4.get();
            C24750yX.A0B(instantGameInfoProperties2.A0A);
            c37515HsA2.A03 = ImmutableList.copyOf((Collection) immutableList);
            c37515HsA2.A07();
            ContentWrappingLinearLayoutManager contentWrappingLinearLayoutManager = new ContentWrappingLinearLayoutManager(AbstractC93734aB.A0B(this));
            ((AutoMeasureLinearLayoutManager) contentWrappingLinearLayoutManager).A00 = true;
            contentWrappingLinearLayoutManager.A1y(0);
            BetterRecyclerView betterRecyclerView2 = this.A0G;
            C24750yX.A0F(betterRecyclerView2);
            betterRecyclerView2.A1G(contentWrappingLinearLayoutManager);
            BetterRecyclerView betterRecyclerView3 = this.A0G;
            C24750yX.A0F(betterRecyclerView3);
            betterRecyclerView3.A19((C4K7) c0m4.get());
            if (zA03) {
                A00(this);
            }
        }
        A01(this);
    }

    @Override // p000X.InterfaceC164317lx
    public void D0n(C6TN c6tn) {
        C24750yX.A0G(c6tn, 0);
        this.A0D = c6tn;
    }

    @Override // p000X.InterfaceC164317lx
    public void D5T(InterfaceC187048r6 interfaceC187048r6) {
        C24750yX.A0G(interfaceC187048r6, 0);
        super.A00.A02(interfaceC187048r6);
    }
}
