package androidx.media;

import android.util.SparseIntArray;
import p000X.AbstractC10760Rg;
import p000X.AbstractC44814L6t;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class AudioAttributesImplBase implements AudioAttributesImpl {
    public int A03 = 0;
    public int A00 = 0;
    public int A01 = 0;
    public int A02 = -1;

    @Override // androidx.media.AudioAttributesImpl
    public Object AZu() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        if (this.A00 != audioAttributesImplBase.A00) {
            return false;
        }
        int i = this.A01;
        int i2 = audioAttributesImplBase.A01;
        int i3 = audioAttributesImplBase.A02;
        if (i3 == -1) {
            SparseIntArray sparseIntArray = AudioAttributesCompat.A01;
            if ((i2 & 1) != 1) {
                if ((i2 & 4) == 4) {
                }
            }
        } else if (i3 == 6) {
            i2 |= 4;
        } else if (i3 == 7) {
            i2 |= 1;
        }
        return i == (i2 & 273) && this.A03 == audioAttributesImplBase.A03 && this.A02 == i3;
    }

    public int hashCode() {
        return AbstractC44814L6t.A03(Integer.valueOf(this.A00), Integer.valueOf(this.A01), Integer.valueOf(this.A03), Integer.valueOf(this.A02));
    }

    public String toString() {
        String strA0V;
        StringBuilder sbA0o = AnonymousClass001.A0o("AudioAttributesCompat:");
        int i = this.A02;
        if (i != -1) {
            sbA0o.append(" stream=");
            sbA0o.append(i);
            sbA0o.append(" derived");
        }
        sbA0o.append(" usage=");
        int i2 = this.A03;
        SparseIntArray sparseIntArray = AudioAttributesCompat.A01;
        switch (i2) {
            case 0:
                strA0V = "USAGE_UNKNOWN";
                break;
            case 1:
                strA0V = "USAGE_MEDIA";
                break;
            case 2:
                strA0V = "USAGE_VOICE_COMMUNICATION";
                break;
            case 3:
                strA0V = "USAGE_VOICE_COMMUNICATION_SIGNALLING";
                break;
            case 4:
                strA0V = "USAGE_ALARM";
                break;
            case 5:
                strA0V = "USAGE_NOTIFICATION";
                break;
            case 6:
                strA0V = "USAGE_NOTIFICATION_RINGTONE";
                break;
            case 7:
                strA0V = "USAGE_NOTIFICATION_COMMUNICATION_REQUEST";
                break;
            case 8:
                strA0V = "USAGE_NOTIFICATION_COMMUNICATION_INSTANT";
                break;
            case 9:
                strA0V = "USAGE_NOTIFICATION_COMMUNICATION_DELAYED";
                break;
            case 10:
                strA0V = "USAGE_NOTIFICATION_EVENT";
                break;
            case 11:
                strA0V = "USAGE_ASSISTANCE_ACCESSIBILITY";
                break;
            case 12:
                strA0V = "USAGE_ASSISTANCE_NAVIGATION_GUIDANCE";
                break;
            case 13:
                strA0V = "USAGE_ASSISTANCE_SONIFICATION";
                break;
            case 14:
                strA0V = "USAGE_GAME";
                break;
            case 15:
            default:
                strA0V = AbstractC10760Rg.A0V("unknown usage ", i2);
                break;
            case 16:
                strA0V = "USAGE_ASSISTANT";
                break;
        }
        sbA0o.append(strA0V);
        sbA0o.append(" content=");
        sbA0o.append(this.A00);
        sbA0o.append(" flags=0x");
        return AnonymousClass001.A0e(Integer.toHexString(this.A01).toUpperCase(), sbA0o);
    }
}
