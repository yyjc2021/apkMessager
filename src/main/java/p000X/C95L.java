package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.quickreply.logging.type.QuickReplyLoggingType;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.widget.threadmessage.MontageRingUserTileView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.user.model.UserKey;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Optional;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.95L */
/* loaded from: classes5.dex */
public final class C95L extends C4K7 {
    public FbUserSession A00;
    public C95K A01;
    public C137466cK A02;
    public InterfaceC187048r6 A03;
    public boolean A04;
    public final C273418w A05 = C273318u.A00(69132);
    public final C273418w A06 = C273318u.A00(147733);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:227:0x01ba  */
    @Override // p000X.C4K7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bro(C44C c44c, int i) {
        ImmutableList immutableList;
        QuickReplyItem quickReplyItem;
        ThreadKey threadKey;
        ImmutableList immutableList2;
        QuickReplyItem quickReplyItem2;
        EnumC34131dQ enumC34131dQ;
        AbstractC38141kx abstractC38141kx;
        C24750yX.A0G(c44c, 0);
        if (this.A02 != null) {
            C8Y4 c8y4A00 = C8Y4.A00(getItemViewType(i));
            C24750yX.A0C(c8y4A00);
            int iOrdinal = c8y4A00.ordinal();
            if (iOrdinal == 1) {
                C9AU c9au = (C9AU) c44c;
                C137466cK c137466cK = this.A02;
                if (c137466cK == null || (immutableList = c137466cK.A00) == null || (quickReplyItem = (QuickReplyItem) immutableList.get(i)) == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C137466cK c137466cK2 = this.A02;
                if (c137466cK2 == null || (threadKey = c137466cK2.A01) == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (quickReplyItem.A02 != C8Y2.MONTAGE_CONSUMER_PILL) {
                    throw AnonymousClass001.A0L("view type should not be unknown");
                }
                c9au.A02 = quickReplyItem;
                c9au.A03 = threadKey;
                MigColorScheme migColorScheme = (MigColorScheme) C273318u.A05(c9au.A00, 66203);
                View view = c9au.A0I;
                view.setBackground(A0C.A00(AbstractC93734aB.A0B(view), migColorScheme));
                UserKey userKey = quickReplyItem.A05;
                String str = quickReplyItem.A0B;
                if (userKey == null || str == null || str.length() == 0) {
                    return;
                }
                Optional optionalA03 = ((C51442Pk) AbstractC29061Hl.A04(c9au.A00, fbUserSession, 65743)).A03(AbstractC93734aB.A09(userKey.f3830id));
                boolean z = optionalA03.isPresent() ? ((MontageBucketPreview) optionalA03.get()).A0B : false;
                c9au.A05.A03();
                C53512a1 c53512a1A03 = C53512a1.A03(userKey);
                MontageRingUserTileView montageRingUserTileView = c9au.A04;
                montageRingUserTileView.A03(c53512a1A03);
                montageRingUserTileView.setVisibility(0);
                montageRingUserTileView.A00 = migColorScheme.AeB();
                montageRingUserTileView.A02 = true;
                montageRingUserTileView.invalidate();
                montageRingUserTileView.requestLayout();
                montageRingUserTileView.A01 = z ? migColorScheme.BBA() : migColorScheme.BB9();
                BetterTextView betterTextView = c9au.A06;
                betterTextView.setText(str);
                betterTextView.setTextColor(migColorScheme.B7S());
                return;
            }
            if (iOrdinal != 0) {
                throw AnonymousClass001.A0L("view type should not be unknown");
            }
            C9AV c9av = (C9AV) c44c;
            C137466cK c137466cK3 = this.A02;
            if (c137466cK3 == null || (immutableList2 = c137466cK3.A00) == null || (quickReplyItem2 = (QuickReplyItem) immutableList2.get(i)) == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C137466cK c137466cK4 = this.A02;
            ThreadKey threadKey2 = c137466cK4 != null ? c137466cK4.A01 : null;
            C95K c95k = this.A01;
            boolean z2 = this.A04;
            InterfaceC187048r6 interfaceC187048r6 = this.A03;
            FbUserSession fbUserSession2 = this.A00;
            if (fbUserSession2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            View view2 = c9av.A00;
            MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(view2.getContext(), 66203);
            LinearLayout linearLayout = c9av.A01;
            if (linearLayout != null) {
                linearLayout.setBackground(A0C.A00(AbstractC93734aB.A0B(linearLayout), migColorSchemeA0Z));
                if (!C0BV.A01(migColorSchemeA0Z.BHB())) {
                    c9av.A01.setElevation(C0CS.A00(AbstractC93734aB.A0B(c9av.A00), 1.0f));
                }
                ((C1072752b) C1C7.A02(AbstractC93734aB.A0B(c9av.A00), fbUserSession2, 49244)).A03(threadKey2);
                c9av.A05.setTextColor(migColorSchemeA0Z.B7S());
            }
            View view3 = c9av.A00;
            Resources resources = view3.getResources();
            FrameLayout.LayoutParams layoutParams = z2 ? new FrameLayout.LayoutParams(-1, -2) : new FrameLayout.LayoutParams(-2, resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190091));
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = resources.getDimensionPixelSize(2132344832);
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = resources.getDimensionPixelSize(2132344832);
            layoutParams.gravity = z2 ? 5 : 17;
            view3.setLayoutParams(layoutParams);
            LinearLayout linearLayout2 = c9av.A01;
            FrameLayout.LayoutParams layoutParamsA0J = AbstractC165627oS.A0J(linearLayout2);
            layoutParamsA0J.gravity = z2 ? 5 : 17;
            ((ViewGroup.MarginLayoutParams) layoutParamsA0J).leftMargin = z2 ? resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190015) : 0;
            ((ViewGroup.MarginLayoutParams) layoutParamsA0J).bottomMargin = z2 ? resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001b) : 0;
            linearLayout2.setPadding(linearLayout2.getPaddingLeft(), z2 ? resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19000d) : 0, linearLayout2.getPaddingRight(), z2 ? resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19000d) : 0);
            linearLayout2.setLayoutParams(layoutParamsA0J);
            c9av.A01.setVisibility(0);
            c9av.A04.A03();
            c9av.A05.setText("");
            if (quickReplyItem2.A01 != QuickReplyLoggingType.A07) {
                view2.setOnLongClickListener(new K0P(c95k, quickReplyItem2, 0));
            }
            C8Y2 c8y2 = quickReplyItem2.A02;
            if (c8y2 == null) {
                C9AV.A00(c9av, quickReplyItem2);
                return;
            }
            if (c8y2 == C8Y2.BUSINESS_LEAD_FORM) {
                if (!C18N.A1V(C1DO.A0A, C1CO.A03(), 72340533598492060L) || (abstractC38141kx = quickReplyItem2.A06) == null || abstractC38141kx.A0G("ad_id") == null) {
                    enumC34131dQ = EnumC34131dQ.A2j;
                } else if (c8y2 == C8Y2.POLL) {
                    enumC34131dQ = EnumC34131dQ.A5p;
                } else if (c8y2 == C8Y2.PROMPT) {
                    enumC34131dQ = EnumC34131dQ.A7D;
                } else {
                    C9AV.A00(c9av, quickReplyItem2);
                }
                int iB7L = migColorSchemeA0Z.B7L();
                C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                if (interfaceC187048r6 != null) {
                    iB7L = ((C84583wT) AbstractC272018e.A05(67372)).A03(migColorSchemeA0Z, interfaceC187048r6.BIk());
                }
                Drawable drawableA0A = c45761zkA0O.A0A(enumC34131dQ, iB7L);
                C43961wV c43961wV = c9av.A04;
                AbstractC93744aC.A09(c43961wV).setBackground(drawableA0A);
                c43961wV.A04();
                BetterTextView betterTextView2 = c9av.A05;
                String str2 = quickReplyItem2.A0B;
                C24750yX.A0B(str2);
                int length = str2.length() - 1;
                int i2 = 0;
                boolean z3 = false;
                while (i2 <= length) {
                    int i3 = length;
                    if (!z3) {
                        i3 = i2;
                    }
                    boolean zA1K = AbstractC93764aE.A1K(str2, i3);
                    if (z3) {
                        if (!zA1K) {
                            break;
                        } else {
                            length--;
                        }
                    } else if (zA1K) {
                        i2++;
                    } else {
                        z3 = true;
                    }
                }
                betterTextView2.setText(AbstractC93754aD.A0o(length, i2, str2));
            }
            view2.setOnClickListener(new ViewOnClickListenerC27921DEu(i, 0, c95k, threadKey2, quickReplyItem2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public C44C Byn(ViewGroup viewGroup, int i) {
        C9AU c9au;
        C24750yX.A0G(viewGroup, 0);
        C8Y4 c8y4A00 = C8Y4.A00(i);
        C24750yX.A0C(c8y4A00);
        Context context = viewGroup.getContext();
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        int iOrdinal = c8y4A00.ordinal();
        if (iOrdinal == 1) {
            View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0576, viewGroup, false);
            C273418w.A0G(this.A06);
            List list = C44C.A0J;
            C18O.A1L(fbUserSessionA0G, 1, viewInflate);
            C9AU c9au2 = new C9AU(viewInflate);
            c9au2.A01 = fbUserSessionA0G;
            c9au2.A00 = context;
            c9au2.A06 = (BetterTextView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b05b7);
            View viewA02 = AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b05b6);
            C24750yX.A0K(viewA02, "null cannot be cast to non-null type android.view.ViewStub");
            c9au2.A05 = C43961wV.A00((ViewStub) viewA02);
            c9au2.A04 = (MontageRingUserTileView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b0eb6);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C95K c95k = this.A01;
            c9au = c9au2;
            if (c95k != null) {
                c9au2.A0I.setOnClickListener(new A7l(c9au2, c95k, 4));
                c9au = c9au2;
            }
        } else {
            if (iOrdinal != 0) {
                throw AnonymousClass001.A0L("view type should not be unknown");
            }
            View viewInflate2 = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e0577, viewGroup, false);
            C273418w.A0G(this.A05);
            List list2 = C44C.A0J;
            C24750yX.A0H(fbUserSessionA0G, 1, viewInflate2);
            C9AV c9av = new C9AV(viewInflate2);
            c9av.A02 = fbUserSessionA0G;
            c9av.A00 = viewInflate2;
            c9av.A03 = (C202429iw) C272118f.A01(101010);
            c9av.A01 = (LinearLayout) AbstractC07540Bh.A02(viewInflate2, R.id._name_removed__res_0x7f0b1271);
            c9av.A05 = (BetterTextView) AbstractC07540Bh.A02(viewInflate2, R.id._name_removed__res_0x7f0b1276);
            View viewA022 = AbstractC07540Bh.A02(viewInflate2, R.id._name_removed__res_0x7f0b1273);
            C24750yX.A0K(viewA022, "null cannot be cast to non-null type android.view.ViewStub");
            c9av.A04 = C43961wV.A00((ViewStub) viewA022);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c9au = c9av;
        }
        return c9au;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        ImmutableList immutableList;
        C137466cK c137466cK = this.A02;
        if (c137466cK == null || (immutableList = c137466cK.A00) == null) {
            return 0;
        }
        return immutableList.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public int getItemViewType(int i) {
        C8Y4 c8y4;
        ImmutableList immutableList;
        QuickReplyItem quickReplyItem;
        C137466cK c137466cK = this.A02;
        if (c137466cK == null || (immutableList = c137466cK.A00) == null || (quickReplyItem = (QuickReplyItem) immutableList.get(i)) == null || (c8y4 = quickReplyItem.A03) == null) {
            c8y4 = C8Y4.DEFAULT_QUICK_REPLY;
        }
        return c8y4.ordinal();
    }
}
