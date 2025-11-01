package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.highlightstab.listener.impl.HighlightsCommonUtils$openComposer$1;
import com.facebook.messaging.highlightstab.model.HighlightsAttachmentContent;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.highlightstab.xsharelibraries.composer.layouts.HighlightsTabComposerMode;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class DB4 {
    public static final DB4 A00 = new DB4();
    public static final Typeface A02 = AbstractC22364AkP.A06();
    public static final PlayerOrigin A01 = new PlayerOrigin(EnumC131616Hn.A0r, "highlights_tab");

    public static final double A00(HighlightsAttachmentContent highlightsAttachmentContent) {
        Integer num;
        C24750yX.A0G(highlightsAttachmentContent, 0);
        if (highlightsAttachmentContent.A04 == null || (num = highlightsAttachmentContent.A01) == null) {
            return 1.0d;
        }
        return r0.intValue() / num.doubleValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A01(InterfaceC881248q interfaceC881248q, HighlightsAttachmentContent highlightsAttachmentContent, HighlightsFeedContent highlightsFeedContent, int i, boolean z) {
        int i2;
        C24750yX.A0G(highlightsFeedContent, 1);
        String str = highlightsFeedContent.A0W;
        if (str == null) {
            str = "";
        }
        Integer num = highlightsAttachmentContent.A03;
        int i3 = CLM.A06.value;
        if (num != null && num.intValue() == i3) {
            num = highlightsAttachmentContent.A00;
        }
        if (z) {
            return AbstractC22356AkH.A0t(interfaceC881248q, String.valueOf(i), str, 2132017710);
        }
        int i4 = CLM.A09.value;
        if (num != null) {
            i2 = num.intValue() != i4 ? 2132017711 : 2132017713;
        }
        return AbstractC480029j.A09(interfaceC881248q, str, i2);
    }

    public static final List A02(HighlightsFeedContent highlightsFeedContent) {
        String str;
        C24750yX.A0G(highlightsFeedContent, 0);
        List list = highlightsFeedContent.A0g;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((HighlightsAttachmentContent) it.next()).A0E == null) {
                    InterfaceC09250Jq interfaceC09250JqACl = C18P.A0X().ACl("attachment_media_url_is_null", 817904216);
                    interfaceC09250JqACl.A8c("content_id", highlightsFeedContent.A0O);
                    interfaceC09250JqACl.A8a("feed_type", highlightsFeedContent.A01);
                    interfaceC09250JqACl.A8b(AbstractC76793hO.A00(635), AbstractC93754aD.A0A(highlightsFeedContent.A0K));
                    ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayListA1R.add(C5I4.A03.A01(it2.next(), HHC.A00));
                    }
                    interfaceC09250JqACl.A8e("attachment_list", (String[]) arrayListA1R.toArray(new String[0]));
                    interfaceC09250JqACl.report();
                }
            }
        }
        if (list.isEmpty() || (str = ((HighlightsAttachmentContent) AbstractC12100Xa.A0U(list)).A0E) == null || str.length() == 0) {
            return C17700kr.A00;
        }
        Integer num = ((HighlightsAttachmentContent) AbstractC12100Xa.A0U(list)).A03;
        int i = CLM.A09.value;
        if (num != null && num.intValue() == i && list.size() == 1) {
            return C24750yX.A07(AbstractC12100Xa.A0U(list));
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            String str2 = ((HighlightsAttachmentContent) obj).A0E;
            if (str2 != null && str2.length() != 0) {
                arrayListA0t.add(obj);
            }
        }
        return arrayListA0t;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(Context context, SpannableStringBuilder spannableStringBuilder, HighlightsFeedContent highlightsFeedContent, String str) {
        Resources resources;
        int i;
        Object[] objArr;
        C24750yX.A0G(context, 0);
        String str2 = highlightsFeedContent.A0d;
        if (str == null) {
            str = highlightsFeedContent.A0Y;
        }
        int iA0A = C18P.A0A(highlightsFeedContent.A0o);
        if (1 <= iA0A) {
            if (iA0A < 366) {
                if (str2 == null || str2.length() == 0) {
                    resources = context.getResources();
                    i = 2132019206;
                    objArr = new Object[]{str};
                } else {
                    resources = context.getResources();
                    i = 2132019203;
                    objArr = new Object[]{str, str2};
                }
            } else if (str2 == null || str2.length() == 0) {
                resources = context.getResources();
                i = 2132019207;
                objArr = new Object[]{str};
            } else {
                resources = context.getResources();
                i = 2132019204;
                objArr = new Object[]{str, str2};
            }
        } else if (-365 <= iA0A && iA0A < 0) {
            if (str2 == null || str2.length() == 0) {
                resources = context.getResources();
                i = 2132019205;
                objArr = new Object[]{str};
            } else {
                resources = context.getResources();
                i = 2132019202;
                objArr = new Object[]{str, str2};
            }
        }
        spannableStringBuilder.append((CharSequence) resources.getString(i, objArr));
    }

    public static final void A04(C22485AmP c22485AmP, HighlightsFeedContent highlightsFeedContent) {
        boolean zA0V = C24750yX.A0V(highlightsFeedContent, c22485AmP);
        if (AbstractC061004r.A0I(Integer.valueOf(highlightsFeedContent.A01), new Integer[]{Integer.valueOf(CLU.A03.value), Integer.valueOf(CLU.A0N.value), Integer.valueOf(CLU.A0A.value)})) {
            AbstractC27692D0b.A01(c22485AmP, highlightsFeedContent, null, zA0V);
            return;
        }
        FriendsTabFragment friendsTabFragment = c22485AmP.A00;
        Context context = friendsTabFragment.getContext();
        Fragment fragment = friendsTabFragment.mParentFragment;
        if (context == null || fragment == null) {
            return;
        }
        Lifecycle lifecycle = friendsTabFragment.getLifecycle();
        C0X0 parentFragmentManager = fragment.getParentFragmentManager();
        FbUserSession fbUserSession = friendsTabFragment.A03;
        Preconditions.checkNotNull(fbUserSession);
        View view = friendsTabFragment.mView;
        AbstractC93754aD.A1N(lifecycle, fbUserSession, 3);
        HighlightsTabComposerMode highlightsTabComposerMode = HighlightsTabComposerMode.A04;
        Long l = highlightsFeedContent.A0L;
        if (l != null) {
            long jLongValue = l.longValue();
            AbstractC42681u7.A02(null, AbstractC43031uk.A00(), new HighlightsCommonUtils$openComposer$1(context, null, view, parentFragmentManager, lifecycle, fbUserSession, highlightsFeedContent, highlightsTabComposerMode, "", null, null, jLongValue), LifecycleKt.getCoroutineScope(lifecycle), 2);
        }
    }

    public static final boolean A05(HighlightsAttachmentContent highlightsAttachmentContent) {
        String str;
        Integer num = highlightsAttachmentContent.A03;
        int i = CLM.A06.value;
        if (num == null || num.intValue() != i) {
            return false;
        }
        String str2 = highlightsAttachmentContent.A0E;
        if ((str2 == null || str2.length() == 0) && ((str = highlightsAttachmentContent.A0I) == null || str.length() == 0)) {
            return false;
        }
        String str3 = highlightsAttachmentContent.A0A;
        if (str3 != null && str3.length() != 0) {
            return false;
        }
        String str4 = highlightsAttachmentContent.A09;
        return str4 == null || str4.length() == 0;
    }

    public final boolean A06(HighlightsFeedContent highlightsFeedContent) {
        C24750yX.A0G(highlightsFeedContent, 0);
        if (AbstractC27691D0a.A00(highlightsFeedContent) == CLU.A0C) {
            return false;
        }
        if (highlightsFeedContent.A01 == CLU.A0F.value) {
            return false;
        }
        String str = highlightsFeedContent.A0P;
        return !(str == null || AbstractC18130li.A0Q(str));
    }
}
