package p000X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.sticker.event.StickerClickEvent;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DxW */
/* loaded from: classes6.dex */
public final class C29738DxW extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1546$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29738DxW(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, int i2) {
        super(1);
        this.f1546$t = i2;
        this.A03 = obj;
        this.A04 = obj2;
        this.A05 = obj3;
        this.A02 = obj4;
        this.A01 = obj5;
        this.A00 = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        JZA jza;
        switch (this.f1546$t) {
            case 0:
                Canvas canvas = (Canvas) obj;
                C24750yX.A0G(canvas, 0);
                int iSave = canvas.save();
                canvas.clipRect((Rect) this.A03);
                RectF rectF = (RectF) this.A04;
                if (rectF != null) {
                    canvas.clipRect(rectF);
                }
                AbstractC22352AkD.A1V(this.A05, canvas);
                canvas.restoreToCount(iSave);
                CWD cwd = (CWD) this.A02;
                if (cwd != null && (jza = (JZA) this.A01) != null) {
                    int i = this.A00;
                    Paint paint = new Paint(1);
                    int i2 = jza.A02;
                    if (i == 0) {
                        i2 &= 16777215;
                    } else if (i != 255) {
                        i2 = (i2 & 16777215) | ((((i2 >>> 24) * (i + (i >> 7))) >> 8) << 24);
                    }
                    paint.setColor(i2);
                    paint.setStrokeWidth(jza.A01);
                    paint.setStyle(Paint.Style.STROKE);
                    cwd.A00(canvas, paint);
                    break;
                }
                break;
            case 1:
                C2JG c2jg = (C2JG) this.A02;
                List list = (List) c2jg.A00();
                list.set(this.A00, ((C27484Cvt) obj).A00());
                AbstractC22355AkG.A1P((C2JG) this.A01, C25195Bs0.A05((C25195Bs0) this.A05, AbstractC22356AkH.A0x(this.A04), AbstractC22356AkH.A0x(this.A03), list));
                c2jg.A03(list);
                break;
            default:
                ComposerEvent composerEventA0j = AbstractC22360AkL.A0j(obj);
                if (composerEventA0j instanceof StickerClickEvent) {
                    C24847BmO c24847BmO = (C24847BmO) this.A05;
                    C41792Jnf c41792Jnf = c24847BmO.A03;
                    FbUserSession fbUserSession = (FbUserSession) this.A03;
                    ThreadKey threadKey = c24847BmO.A05;
                    boolean zA1T = threadKey.A1T();
                    Sticker sticker = (Sticker) this.A04;
                    List list2 = c24847BmO.A0C;
                    c41792Jnf.A02(fbUserSession, sticker, c24847BmO.A0B, "AVATAR_STICKER", list2.size(), list2.size(), this.A00, threadKey.A04, zA1T, ((C22641Ap3) this.A01).A09);
                    c24847BmO.A06.A08(((StickerClickEvent) composerEventA0j).A00);
                    InterfaceC30135E9v interfaceC30135E9v = c24847BmO.A0A;
                    if (interfaceC30135E9v != null) {
                        interfaceC30135E9v.AGj();
                    }
                }
                ((C4H5) this.A02).ARf(composerEventA0j);
                break;
        }
        return C0Es.A00;
    }
}
