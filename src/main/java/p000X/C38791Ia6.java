package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.photos.editing.BatteryStickerView;

/* renamed from: X.Ia6, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38791Ia6 extends AbstractC42001JtZ {
    public FbUserSession A00;

    @Override // p000X.AbstractC42001JtZ
    public void A0J(Object obj) {
        super.A0J(obj);
        if ((obj instanceof EnumC39740Iu9) && ((EnumC39740Iu9) obj).ordinal() == 1) {
            BatteryStickerView batteryStickerView = (BatteryStickerView) this.A05;
            float fA01 = batteryStickerView.A0K.A01();
            if (batteryStickerView.A00 != fA01) {
                batteryStickerView.A00 = fA01;
                BatteryStickerView.A00(batteryStickerView);
                batteryStickerView.invalidate();
            }
        }
    }
}
