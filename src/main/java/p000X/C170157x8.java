package p000X;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.TypefaceSpan;
import android.util.SparseArray;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* renamed from: X.7x8 */
/* loaded from: classes5.dex */
public final class C170157x8 implements InterfaceC22237AiH {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A03;
    public final InterfaceC22290AjA A05;
    public final C0K4 A06;
    public final C0K4 A07;
    public final Context A08;
    public final LifecycleOwner A09;
    public final C273418w A04 = C273318u.A00(68981);
    public final C273418w A02 = C273318u.A00(69065);

    public C170157x8(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, InterfaceC22290AjA interfaceC22290AjA) {
        this.A08 = context;
        this.A00 = fbUserSession;
        this.A09 = lifecycleOwner;
        this.A05 = interfaceC22290AjA;
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 83035);
        this.A01 = C273318u.A01(context, 132832);
        Integer num = C0RG.A00;
        this.A06 = AnonymousClass016.A00(num, new C186568qF(this, 31));
        this.A07 = AnonymousClass016.A00(num, new C186568qF(this, 32));
    }

    @NeverInline
    public static final Integer A00(C170157x8 c170157x8, BQK bqk) {
        if (C18P.A1Z(c170157x8.A06) && !bqk.A06) {
            return C0RG.A01;
        }
        if (C18P.A1Z(c170157x8.A07) && bqk.A06) {
            return C0RG.A00;
        }
        return null;
    }

    @Override // p000X.InterfaceC22237AiH
    public /* synthetic */ EnumC78663l7 Avx() {
        return null;
    }

    @Override // p000X.InterfaceC22237AiH
    public /* synthetic */ int B2p(Context context, InterfaceC22182AhB interfaceC22182AhB, InterfaceC164647mX interfaceC164647mX) {
        return AbstractC188538ue.A00(context, this, interfaceC22182AhB, interfaceC164647mX);
    }

    @Override // p000X.InterfaceC22237AiH
    public CharSequence B2u(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
        String string;
        Integer numA00;
        Context context;
        String strA0Z;
        int length;
        C24750yX.A0G(interfaceC21908AcS, 1);
        StickerPackMetadata stickerPackMetadataA0r = AbstractC165637oT.A0r(interfaceC21908AcS);
        String str = stickerPackMetadataA0r != null ? stickerPackMetadataA0r.A03 : null;
        if (str == null) {
            string = "No valid media template key to display quest nux.";
        } else {
            BQK bqkA00 = ((CX7) C273418w.A0D(this.A03)).A00(str);
            if (bqkA00 != null && (numA00 = A00(this, bqkA00)) != null) {
                int iIntValue = numA00.intValue();
                if (iIntValue == 1) {
                    context = this.A08;
                    String strA0t = C18N.A0t(context, 2132034882);
                    String strA0t2 = C18N.A0t(context, 2132034881);
                    strA0Z = AbstractC18140lj.A0Z(strA0t, "[[Complete a quest]]", strA0t2);
                    length = strA0t2.length();
                } else if (iIntValue == 0) {
                    context = this.A08;
                    strA0Z = C18N.A0t(context, 2132034883);
                    length = strA0Z.length();
                }
                SpannableString spannableString = new SpannableString(strA0Z);
                spannableString.setSpan(new ForegroundColorSpan(this.A05.BHJ(context)), 0, length, 33);
                spannableString.setSpan(new TypefaceSpan(C2I4.A02.A00(context)), 0, length, 33);
                return spannableString;
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("No valid nux to display for unlockable avatar sticker. viewerEntitlement: ");
            sbA0k.append(bqkA00 != null ? Boolean.valueOf(bqkA00.A06) : null);
            sbA0k.append(" isCompleteQuestMimicryEnabled: ");
            sbA0k.append(C18P.A1Z(this.A06));
            sbA0k.append(" isSeeAllQuestsMimicryEnabled: ");
            sbA0k.append(C18P.A1Z(this.A07));
            string = sbA0k.toString();
        }
        C18960nH.A0E("UnlockableAvatarStickersNuxProvider", string);
        return "";
    }

    @Override // p000X.InterfaceC22237AiH
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        C186258ph c186258ph;
        C24750yX.A0G(interfaceC21908AcS, 0);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        StickerPackMetadata stickerPackMetadata = (StickerPackMetadata) interfaceC164647mX.B09(C5WU.A00);
        if (stickerPackMetadata == null || (c186258ph = (C186258ph) interfaceC164647mX.B09(C131106Et.A00)) == null) {
            return false;
        }
        String str = stickerPackMetadata.A05;
        C24750yX.areEqual(str, "2191329907595522");
        boolean z = stickerPackMetadata.A06;
        String str2 = stickerPackMetadata.A03;
        boolean z2 = c186258ph.A01;
        if (!((AbstractC187088rA) interfaceC164647mX).A0F && C24750yX.areEqual(str, "2191329907595522") && z && str2 != null && z2) {
            return C18P.A1Z(this.A06) || C18P.A1Z(this.A07);
        }
        return false;
    }

    @Override // p000X.InterfaceC22237AiH
    public /* synthetic */ boolean BZD() {
        return false;
    }

    @Override // p000X.InterfaceC22237AiH
    public void CF9(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
        String str;
        BQK bqkA00;
        Integer numA00;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, interfaceC21908AcS);
        StickerPackMetadata stickerPackMetadataA0r = AbstractC165637oT.A0r(interfaceC21908AcS);
        if (stickerPackMetadataA0r == null || (str = stickerPackMetadataA0r.A03) == null || (bqkA00 = ((CX7) C273418w.A0D(this.A03)).A00(str)) == null || (numA00 = A00(this, bqkA00)) == null) {
            return;
        }
        int iIntValue = numA00.intValue();
        if (iIntValue == zA0Q) {
            D1A.A01(this.A08, bqkA00, C0RG.A00);
        } else {
            if (iIntValue != 0) {
                throw C18N.A16();
            }
            Context context = this.A08;
            Integer num = C0RG.A00;
            C24750yX.A0G(num, zA0Q ? 1 : 0);
            String str2 = bqkA00.A00;
            String str3 = bqkA00.A01;
            Boolean boolValueOf = Boolean.valueOf(zA0Q);
            String strA00 = D1A.A00(num);
            C24750yX.A0G(str2, 0);
            Map mapA10 = AbstractC165637oT.A10("referral_source", strA00, C18N.A17("collection_id", str2), C18N.A17("collection_page_key", str3), C18N.A17("is_first_screen", boolValueOf));
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            if (AbstractC165637oT.A09(linkedHashMapA10, mapA10) < 0) {
                throw AbstractC165607oQ.A0z();
            }
            LinkedHashMap linkedHashMapA102 = C18N.A10();
            Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, AbstractC21108A8p.A00);
            }
            C48944Ndo c48944Ndo = new C48944Ndo(boolValueOf, "com.bloks.www.avatar_bridges_viewer_unlockables.collection_details", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 0L, zA0Q);
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(R.id._name_removed__res_0x7f0b0233, context);
            HYA hya = new HYA(sparseArray);
            MJA mja = LG4.A0Y;
            MJ6 mj6 = LG4.A0a;
            Integer num2 = C0RG.A0C;
            EnumEntries enumEntries = LFq.A01;
            EnumEntries enumEntries2 = EnumC44982LFw.A01;
            c48944Ndo.A01(context, L7U.A03(mja, mj6, num2), hya);
        }
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(((C206459ql) C273418w.A0D(this.A02)).A00), "avatar_stickers_measurement_unlockable_sticker_mustache_text_click");
        C193349Al c193349Al = new C193349Al();
        c193349Al.A07("referrer_surface", "message_thread");
        c193349Al.A07("quest_id", bqkA00.A02);
        c193349Al.A07("quest_name", bqkA00.A05);
        c193349Al.A01(iIntValue != zA0Q ? C9ZL.UNLOCKABLES_SEE_ALL_QUESTS : C9ZL.UNLOCKABLES_COMPLETE_QUEST, "nux_type");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7h(c193349Al, "event_data");
            c62112rgA0A.Beo();
        }
    }

    @Override // p000X.InterfaceC22237AiH
    public /* synthetic */ void CFA(InterfaceC21908AcS interfaceC21908AcS) {
    }

    @Override // p000X.InterfaceC22237AiH
    public void CmT(InterfaceC21908AcS interfaceC21908AcS, C187078r9 c187078r9) {
        String str;
        C24750yX.A0I(c187078r9, interfaceC21908AcS);
        StickerPackMetadata stickerPackMetadataA0r = AbstractC165637oT.A0r(interfaceC21908AcS);
        if (stickerPackMetadataA0r == null || (str = stickerPackMetadataA0r.A03) == null) {
            return;
        }
        AbstractC42681u7.A02(null, AbstractC43031uk.A02(C0RG.A00), new C29053DmF(this, c187078r9, str, null, 12), LifecycleOwnerKt.getLifecycleScope(this.A09), 2);
    }
}
