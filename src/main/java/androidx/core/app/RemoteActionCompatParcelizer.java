package androidx.core.app;

import android.app.PendingIntent;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import p000X.AbstractC48414N3x;
import p000X.C18P;
import p000X.LMN;
import p000X.ORA;

/* loaded from: classes9.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(AbstractC48414N3x abstractC48414N3x) throws Throwable {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        ORA oraA04 = remoteActionCompat.A01;
        if (abstractC48414N3x.A09(1)) {
            oraA04 = abstractC48414N3x.A04();
        }
        remoteActionCompat.A01 = (IconCompat) oraA04;
        CharSequence charSequence = remoteActionCompat.A03;
        if (abstractC48414N3x.A09(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((LMN) abstractC48414N3x).A05);
        }
        remoteActionCompat.A03 = charSequence;
        CharSequence charSequence2 = remoteActionCompat.A02;
        if (abstractC48414N3x.A09(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((LMN) abstractC48414N3x).A05);
        }
        remoteActionCompat.A02 = charSequence2;
        remoteActionCompat.A00 = (PendingIntent) abstractC48414N3x.A02(remoteActionCompat.A00, 4);
        boolean zA1S = remoteActionCompat.A04;
        if (abstractC48414N3x.A09(5)) {
            zA1S = C18P.A1S(((LMN) abstractC48414N3x).A05);
        }
        remoteActionCompat.A04 = zA1S;
        boolean zA1S2 = remoteActionCompat.A05;
        if (abstractC48414N3x.A09(6)) {
            zA1S2 = C18P.A1S(((LMN) abstractC48414N3x).A05);
        }
        remoteActionCompat.A05 = zA1S2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, AbstractC48414N3x abstractC48414N3x) throws Throwable {
        IconCompat iconCompat = remoteActionCompat.A01;
        abstractC48414N3x.A05(1);
        abstractC48414N3x.A08(iconCompat);
        CharSequence charSequence = remoteActionCompat.A03;
        abstractC48414N3x.A05(2);
        LMN lmn = (LMN) abstractC48414N3x;
        TextUtils.writeToParcel(charSequence, lmn.A05, 0);
        CharSequence charSequence2 = remoteActionCompat.A02;
        abstractC48414N3x.A05(3);
        TextUtils.writeToParcel(charSequence2, lmn.A05, 0);
        abstractC48414N3x.A07(remoteActionCompat.A00, 4);
        boolean z = remoteActionCompat.A04;
        abstractC48414N3x.A05(5);
        lmn.A05.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.A05;
        abstractC48414N3x.A05(6);
        lmn.A05.writeInt(z2 ? 1 : 0);
    }
}
