package p000X;

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.CFy, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25830CFy extends AbstractC30254EFd {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C85F A03;
    public final /* synthetic */ String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25830CFy(Context context, FbUserSession fbUserSession, C85F c85f, String str, String str2, int i) {
        super(str2, "android.widget.Button");
        this.A03 = c85f;
        this.A02 = fbUserSession;
        this.A04 = str;
        this.A01 = context;
        this.A00 = i;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Long lA0g;
        String str = this.A04;
        if (str != null && (lA0g = AbstractC18180ln.A0g(str)) != null) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "nme_benefits");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("event_type", "click");
                c62112rgA0A.A7f("benefit_type", "LABEL");
                c62112rgA0A.A7f("subject_type", "viewer");
                c62112rgA0A.A7f("object_type", "profile");
                c62112rgA0A.A7f("surface", "msgr_thread");
                c62112rgA0A.A6X("subscriber_id", lA0g);
                c62112rgA0A.Beo();
            }
        }
        Context context = this.A01;
        if (str != null) {
            HXU.A00(context);
            HYA hyaA00 = AbstractC40364JBh.A00(context, null, true);
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            BitSet bitSetA1D = AbstractC93734aB.A1D(1);
            linkedHashMapA10.put("profile_id", str);
            bitSetA1D.set(0);
            if (bitSetA1D.nextClearBit(0) < 1) {
                throw AbstractC165607oQ.A0z();
            }
            LinkedHashMap linkedHashMapA102 = C18N.A10();
            Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, DHB.A00);
            }
            new C48944Ndo(true, "com.bloks.www.nme.fb_profile.verified_label_education_bottom_sheet", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 0L, true).A01(context, new C44971LEw(null, null, null, null, null), hyaA00);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        C24750yX.A0G(textPaint, 0);
        super.updateDrawState(textPaint);
        textPaint.setColor(this.A00);
        textPaint.setUnderlineText(false);
    }
}
