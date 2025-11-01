package p000X;

import android.app.PendingIntent;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* renamed from: X.5vu */
/* loaded from: classes4.dex */
public class C125735vu {

    @Deprecated
    public int A00;
    public PendingIntent A01;
    public IconCompat A02;
    public CharSequence A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public final int A07;
    public final Bundle A08;
    public final boolean A09;
    public final C125745vv[] A0A;
    public final C125745vv[] A0B;

    public C125735vu(PendingIntent pendingIntent, Bundle bundle, IconCompat iconCompat, CharSequence charSequence, C125745vv[] c125745vvArr, C125745vv[] c125745vvArr2, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A06 = true;
        this.A02 = iconCompat;
        if (iconCompat != null) {
            int i2 = iconCompat.A02;
            if ((i2 == -1 ? ((Icon) iconCompat.A06).getType() : i2) == 2) {
                this.A00 = iconCompat.A03();
            }
        }
        this.A03 = C1518078k.A02(charSequence);
        this.A01 = pendingIntent;
        this.A08 = bundle == null ? C18N.A0G() : bundle;
        this.A0A = c125745vvArr;
        this.A0B = c125745vvArr2;
        this.A04 = z;
        this.A07 = i;
        this.A06 = z2;
        this.A09 = z3;
        this.A05 = z4;
    }

    public CharSequence A00() {
        return this instanceof C125755vw ? ((C125755vw) this).A00.A05 ? "Stop Tracing" : "Begin Tracing" : this.A03;
    }

    public C125735vu(PendingIntent pendingIntent, IconCompat iconCompat, CharSequence charSequence) {
        this(pendingIntent, C18N.A0G(), iconCompat, charSequence, null, null, 0, true, true, false, false);
    }

    public C125735vu(PendingIntent pendingIntent, CharSequence charSequence, int i) {
        this(pendingIntent, i != 0 ? IconCompat.A00(null, "", i) : null, charSequence);
    }
}
