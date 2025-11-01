package p000X;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.widget.TextView;
import com.facebook.rendercore.text.RCTextView;

/* renamed from: X.Tkk, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59241Tkk implements InterfaceC50541OXp {

    /* renamed from: $t */
    public final int f3413$t;

    public C59241Tkk(int i) {
        this.f3413$t = i;
    }

    @Override // p000X.InterfaceC50541OXp
    public /* bridge */ /* synthetic */ NMM AJK(View view, NMM nmm, Object obj) {
        switch (this.f3413$t) {
            case 0:
                return new SM4((BitmapDrawable) obj, view, null, nmm);
            case 1:
                return new SME(view, null, (SMS) obj, nmm);
            case 2:
                return new SM8((ColorDrawable) obj, view, null, nmm);
            case 3:
                return new SMB((GradientDrawable) obj, view, null, nmm);
            case 4:
                return new SM9((ShapeDrawable) obj, view, null, nmm);
            case 5:
                return new SMF(view, nmm, (C59563TsS) obj);
            case 6:
                return new SM6((StateListDrawable) obj, view, null, nmm);
            case 7:
                return new SMT((TextView) view, nmm);
            case 8:
                return new SMV(view, nmm);
            case 9:
                return new SM5(view, (C2FW) obj, null, nmm);
            case 10:
                return new SMA(view, (C64X) obj, null, nmm);
            case 11:
                return new SM3(view, (AbstractC37117Hio) obj, null, nmm);
            case 12:
                return new SM7(view, (C2K6) obj, nmm);
            case 13:
                return new SMC(view, (C2KV) obj, nmm);
            case 14:
                return new SMU((RCTextView) view, nmm);
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC50541OXp
    public Class B29() {
        switch (this.f3413$t) {
            case 0:
                return SM4.class;
            case 1:
                return SME.class;
            case 2:
                return SM8.class;
            case 3:
                return SMB.class;
            case 4:
                return SM9.class;
            case 5:
                return SMF.class;
            case 6:
                return SM6.class;
            case 7:
                return SMT.class;
            case 8:
                return SMV.class;
            case 9:
                return SM5.class;
            case 10:
                return SMA.class;
            case 11:
                return SM3.class;
            case 12:
                return SM7.class;
            case 13:
                return SMC.class;
            case 14:
                return SMU.class;
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC50541OXp
    public Class B2x() {
        Class cls;
        switch (this.f3413$t) {
            case 0:
                cls = BitmapDrawable.class;
                break;
            case 1:
                cls = SMS.class;
                break;
            case 2:
                cls = ColorDrawable.class;
                break;
            case 3:
                cls = GradientDrawable.class;
                break;
            case 4:
                cls = ShapeDrawable.class;
                break;
            case 5:
                cls = C59563TsS.class;
                break;
            case 6:
                cls = StateListDrawable.class;
                break;
            case 7:
                cls = TextView.class;
                break;
            case 8:
                cls = View.class;
                break;
            case 9:
                cls = C2FW.class;
                break;
            case 10:
                cls = C64X.class;
                break;
            case 11:
                cls = AbstractC37117Hio.class;
                break;
            case 12:
                cls = C2K6.class;
                break;
            case 13:
                cls = C2KV.class;
                break;
            case 14:
                cls = RCTextView.class;
                break;
            default:
                cls = null;
                break;
        }
        return cls;
    }
}
