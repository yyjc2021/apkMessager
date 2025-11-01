package p000X;

import android.content.Context;
import android.text.Spannable;
import android.text.style.UnderlineSpan;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.aibot.getinfo.model.AiBotGetInfoModel;
import com.facebook.xapp.messaging.contextualmessage.model.ContextualMessageEntity;
import com.facebook.xapp.messaging.threadview.model.inlineentity.InlineEntityMetadata;
import com.facebook.xapp.messaging.threadview.model.inlineentity.aibot.getinfo.AiBotGetInfoEntity;
import com.facebook.xapp.messaging.threadview.model.inlineentity.aibot.task.ContextualMessageInlineEntity;
import com.facebook.xapp.messaging.threadview.model.inlineentity.aibot.threadsurfing.AiBotThreadSurfingEntity;
import com.facebook.xapp.messaging.threadview.model.inlineentity.intf.InlineEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public abstract class D1G {
    public static final void A00(Context context, Spannable spannable, Fragment fragment, FbUserSession fbUserSession, BTI bti, ThreadKey threadKey, C27284Crx c27284Crx, C27285Cry c27285Cry, InlineEntityMetadata inlineEntityMetadata, InterfaceC164647mX interfaceC164647mX, Function0 function0, boolean z) {
        String str;
        List list;
        int iA04;
        int length;
        Object cgf;
        AiBotGetInfoEntity aiBotGetInfoEntity;
        String str2;
        String str3;
        String string;
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(context, fragment, spannable);
        C24750yX.A0G(threadKey, 5);
        if (inlineEntityMetadata != null) {
            Map map = inlineEntityMetadata.A00;
            if (map.isEmpty()) {
                return;
            }
            String strA0g = C18O.A0g(threadKey);
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                C03R c03r = (C03R) entryA13.getKey();
                List<InlineEntity> list2 = (List) entryA13.getValue();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                int i = 0;
                for (InlineEntity inlineEntity : list2) {
                    int i2 = i + 1;
                    if (inlineEntity instanceof ContextualMessageInlineEntity) {
                        if (interfaceC164647mX != null) {
                            ContextualMessageEntity contextualMessageEntity = ((ContextualMessageInlineEntity) inlineEntity).A00;
                            if ((!(interfaceC164647mX instanceof AbstractC187088rA) || !z || !C6EI.A09(interfaceC164647mX)) && c27284Crx != null) {
                                CharSequence charSequenceA00 = AbstractC170677xz.A00(interfaceC164647mX);
                                if (charSequenceA00 == null || (string = charSequenceA00.toString()) == null) {
                                    string = "";
                                }
                                iA04 = AbstractC22357AkI.A04(c03r);
                                length = AbstractC22356AkH.A04(c03r) - AbstractC22357AkI.A04(c03r);
                                A01(spannable, new UnderlineSpan(), iA04, length);
                                cgf = new CGE(threadKey, c27284Crx, contextualMessageEntity, interfaceC164647mX, string);
                                A01(spannable, cgf, iA04, length);
                            }
                        }
                    } else if (inlineEntity instanceof AiBotGetInfoEntity) {
                        if (bti != null && !AbstractC165627oS.A1Z(context, (Function1) bti.A01) && (str2 = (aiBotGetInfoEntity = (AiBotGetInfoEntity) inlineEntity).A06) != null && (str3 = aiBotGetInfoEntity.A03) != null) {
                            String str4 = aiBotGetInfoEntity.A05;
                            String str5 = aiBotGetInfoEntity.A04;
                            arrayListA0t.add(new AiBotGetInfoModel(aiBotGetInfoEntity.A00, aiBotGetInfoEntity.A01, aiBotGetInfoEntity.A02, str4, str2, str3, str5));
                        }
                    } else if (inlineEntity instanceof AiBotThreadSurfingEntity) {
                        AiBotThreadSurfingEntity aiBotThreadSurfingEntity = (AiBotThreadSurfingEntity) inlineEntity;
                        if (c27285Cry != null && (str = aiBotThreadSurfingEntity.A00) != null && (list = aiBotThreadSurfingEntity.A01) != null) {
                            String strQuote = Pattern.quote(str);
                            C24750yX.A0C(strQuote);
                            C10610Qo c10610QoA00 = C03L.A00(spannable, AbstractC22352AkD.A0y(AbstractC10760Rg.A0k("\\b", strQuote, "\\b")));
                            if (c10610QoA00 != null) {
                                iA04 = c10610QoA00.A02().A00;
                                length = str.length();
                                A01(spannable, new UnderlineSpan(), iA04, length);
                                cgf = new CGF(fbUserSession, c27285Cry, interfaceC164647mX, strA0g, str, list, i);
                                A01(spannable, cgf, iA04, length);
                            }
                        }
                    }
                    i = i2;
                }
                if (!arrayListA0t.isEmpty() && bti != null && inlineEntityMetadata.A01 && AbstractC165627oS.A1a(function0)) {
                    int iA042 = AbstractC22357AkI.A04(c03r);
                    int iA043 = AbstractC22356AkH.A04(c03r);
                    A01(spannable, new UnderlineSpan(), iA042, iA043);
                    A01(spannable, new CGG(spannable, fragment, bti, arrayListA0t, iA042, iA043), iA042, iA043);
                }
            }
        }
    }

    public static final void A01(Spannable spannable, Object obj, int i, int i2) {
        if (i < 0 || i2 < 0 || i > spannable.length() || i2 > spannable.length()) {
            return;
        }
        String string = spannable.toString();
        int iCharCount = 0;
        int i3 = 0;
        for (int i4 = 0; iCharCount < string.length() && i4 < i + i3; i4++) {
            int iCodePointAt = string.codePointAt(iCharCount);
            if (iCodePointAt == 8294 || iCodePointAt == 8297) {
                i3++;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        int i5 = i + i3;
        int i6 = i2 + i5;
        int length = spannable.length();
        if (i6 > length) {
            i6 = length;
        }
        spannable.setSpan(obj, i5, i6, 33);
    }
}
