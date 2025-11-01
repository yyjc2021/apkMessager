package p000X;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.LinearLayout;
import com.facebook.messaging.photos.editing.SmartStickerLayer;
import com.facebook.resources.p103ui.FbTextView;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* renamed from: X.IaH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38802IaH extends AbstractC42001JtZ {
    public int A00;
    public int A01;
    public Drawable A02;
    public LinearLayout A03;
    public SmartStickerLayer A04;
    public FbTextView A05;
    public FbTextView A06;
    public SimpleDateFormat A07;
    public SimpleDateFormat A08;
    public Locale A09;
    public Date A0A;

    private void A00() {
        Drawable drawable;
        FbTextView fbTextView = this.A05;
        if (fbTextView == null || (drawable = this.A02) == null) {
            return;
        }
        this.A06.setTextColor(-16777216);
        fbTextView.setTextColor(this.A01);
        drawable.setColorFilter(-1, PorterDuff.Mode.SRC);
    }

    private void A01() {
        Date time = Calendar.getInstance().getTime();
        this.A0A = time;
        String str = this.A08.format(time);
        String str2 = this.A07.format(this.A0A);
        FbTextView fbTextView = this.A05;
        if (fbTextView != null) {
            this.A06.setText(str);
            fbTextView.setText(str2);
        }
    }

    @Override // p000X.AbstractC42001JtZ
    public void A0D() {
        super.A0D();
        A01();
        A00();
    }

    @Override // p000X.AbstractC42001JtZ
    public void A0J(Object obj) {
        FbTextView fbTextView;
        Drawable drawable;
        super.A0J(obj);
        if (obj instanceof EnumC39740Iu9) {
            int iOrdinal = ((EnumC39740Iu9) obj).ordinal();
            if (iOrdinal == 1) {
                A01();
                return;
            }
            if (iOrdinal == 0) {
                Integer num = this.A04.A01;
                if (num == C0RG.A00) {
                    A00();
                    return;
                }
                if (num != C0RG.A01 || (fbTextView = this.A05) == null || (drawable = this.A02) == null) {
                    return;
                }
                this.A06.setTextColor(-1);
                fbTextView.setTextColor(-1);
                drawable.setColorFilter(this.A00, PorterDuff.Mode.SRC);
            }
        }
    }
}
