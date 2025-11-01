package p000X;

import android.content.Context;
import android.text.TextPaint;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inspiration.model.movableoverlay.caption.InspirationCaptionStickerInfo;
import redex.C$StoreFenceHelper;

/* renamed from: X.QWw */
/* loaded from: classes10.dex */
public final class C53688QWw {
    public Boolean A00;
    public Float A01;
    public AbstractC51758P0q A02;
    public InspirationCaptionStickerInfo A03;
    public final Context A04 = C18N.A0D();

    /* JADX WARN: Removed duplicated region for block: B:56:0x006b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AbstractC51758P0q A00(FbUserSession fbUserSession, C53688QWw c53688QWw, InspirationCaptionStickerInfo inspirationCaptionStickerInfo, float f) {
        AbstractC51758P0q abstractC51758P0q;
        AbstractC51758P0q p0o;
        AbstractC51758P0q abstractC51758P0q2;
        C24750yX.A0G(fbUserSession, 0);
        if (c53688QWw.A00 == null) {
            c53688QWw.A00 = C18P.A0b(C1CO.A03(), 72341100534372856L);
        }
        if (inspirationCaptionStickerInfo == null || inspirationCaptionStickerInfo.A09) {
            Context context = c53688QWw.A04;
            P0K p0k = new P0K();
            p0k.A01 = context;
            p0k.A00 = AbstractC81593qX.A04(C18N.A0F(context), 250.0f);
            TextPaint textPaint = new TextPaint(1);
            AbstractC50867Og2.A0o(context, textPaint, -1);
            textPaint.setAlpha(180);
            textPaint.setTextSize(90.0f);
            p0k.A02 = textPaint;
            String string = context.getString(2132018800);
            C24750yX.A0C(string);
            p0k.A03 = string;
            abstractC51758P0q2 = p0k;
        } else if (inspirationCaptionStickerInfo.A07.isEmpty()) {
            Context context2 = c53688QWw.A04;
            P0J p0j = new P0J();
            p0j.A01 = context2;
            p0j.A00 = AbstractC81593qX.A04(C18N.A0F(context2), 250.0f);
            TextPaint textPaint2 = new TextPaint(1);
            AbstractC50867Og2.A0o(context2, textPaint2, C41601rw.A02.A01(context2));
            textPaint2.setAlpha(180);
            textPaint2.setTextSize(90.0f);
            p0j.A02 = textPaint2;
            String string2 = context2.getString(2132018801);
            C24750yX.A0C(string2);
            p0j.A03 = string2;
            abstractC51758P0q2 = p0j;
        } else {
            if (c53688QWw.A02 != null && c53688QWw.A03 == inspirationCaptionStickerInfo) {
                boolean zA1Y = AbstractC22359AkK.A1Y(c53688QWw.A00);
                Float f2 = c53688QWw.A01;
                if (!zA1Y) {
                    c53688QWw.A03 = inspirationCaptionStickerInfo;
                    abstractC51758P0q = c53688QWw.A02;
                    if (abstractC51758P0q != null) {
                        return abstractC51758P0q;
                    }
                    throw AnonymousClass001.A0O();
                }
                c53688QWw.A03 = inspirationCaptionStickerInfo;
                abstractC51758P0q = c53688QWw.A02;
                if (abstractC51758P0q != null) {
                }
                c53688QWw.A02 = p0o;
                c53688QWw.A03 = inspirationCaptionStickerInfo;
                abstractC51758P0q = c53688QWw.A02;
                if (abstractC51758P0q != null) {
                }
            }
            c53688QWw.A01 = Float.valueOf(f);
            int i = inspirationCaptionStickerInfo.A03;
            p0o = i == Pg3.A05.styleIndex ? new P0O(c53688QWw.A04, inspirationCaptionStickerInfo, (float) (f + 0.5d), false) : i == Pg3.A03.styleIndex ? new P0N(c53688QWw.A04, inspirationCaptionStickerInfo, (float) (f + 0.5d), false) : i == Pg3.A02.styleIndex ? new P0L(c53688QWw.A04, inspirationCaptionStickerInfo, false) : new P0M(c53688QWw.A04, inspirationCaptionStickerInfo, (float) (f + 0.5d), false);
            c53688QWw.A02 = p0o;
            c53688QWw.A03 = inspirationCaptionStickerInfo;
            abstractC51758P0q = c53688QWw.A02;
            if (abstractC51758P0q != null) {
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        p0o = abstractC51758P0q2;
        c53688QWw.A02 = p0o;
        c53688QWw.A03 = inspirationCaptionStickerInfo;
        abstractC51758P0q = c53688QWw.A02;
        if (abstractC51758P0q != null) {
        }
    }
}
