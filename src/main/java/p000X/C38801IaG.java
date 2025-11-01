package p000X;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.photos.editing.SmartStickerLayer;
import com.facebook.resources.p103ui.FbTextView;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* renamed from: X.IaG, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38801IaG extends AbstractC42001JtZ {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public Drawable A04;
    public LinearLayout A05;
    public FbUserSession A06;
    public SmartStickerLayer A07;
    public FbTextView A08;
    public FbTextView A09;
    public SimpleDateFormat A0A;
    public SimpleDateFormat A0B;
    public Locale A0C;

    private void A00() {
        Locale locale = this.A0C;
        Date time = Calendar.getInstance(locale).getTime();
        String str = this.A0B.format(time);
        String str2 = this.A0A.format(time);
        this.A08.setText(str.toUpperCase(locale));
        float f = (str2 == null || str2.length() <= 1) ? this.A00 : this.A01;
        FbTextView fbTextView = this.A09;
        fbTextView.setTextSize(f);
        fbTextView.setText(str2);
    }

    @Override // p000X.AbstractC42001JtZ
    public void A0D() {
        super.A0D();
        A00();
        this.A08.setTextColor(this.A02);
        this.A09.setTextColor(-16777216);
        this.A04.setColorFilter(-1, PorterDuff.Mode.SRC);
    }

    @Override // p000X.AbstractC42001JtZ
    public void A0J(Object obj) {
        Drawable drawable;
        int i;
        super.A0J(obj);
        if (obj instanceof EnumC39740Iu9) {
            int iOrdinal = ((EnumC39740Iu9) obj).ordinal();
            if (iOrdinal == 1) {
                A00();
                return;
            }
            if (iOrdinal == 0) {
                Integer num = this.A07.A01;
                if (num == C0RG.A00) {
                    this.A08.setTextColor(this.A02);
                    this.A09.setTextColor(-16777216);
                    drawable = this.A04;
                    i = -1;
                } else {
                    if (num != C0RG.A01) {
                        return;
                    }
                    this.A08.setTextColor(-1);
                    this.A09.setTextColor(-1);
                    drawable = this.A04;
                    i = this.A03;
                }
                drawable.setColorFilter(i, PorterDuff.Mode.SRC);
            }
        }
    }
}
