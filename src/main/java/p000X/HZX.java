package p000X;

import android.util.Pair;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.aibot.page.customcommand.AiPageCustomCommand;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.xapp.messaging.reactions.multi.model.MessageReactionCount;
import java.util.Comparator;

/* loaded from: classes8.dex */
public final class HZX implements Comparator {

    /* renamed from: $t */
    public final int f2160$t;

    public HZX(int i) {
        this.f2160$t = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0080 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0074  */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Comparable comparableValueOf;
        int i;
        int intValue;
        int intValue2;
        Comparable comparableValueOf2;
        L02 l02;
        boolean zA1P;
        boolean zA1P2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        switch (this.f2160$t) {
            case 0:
                C41634Jkp c41634Jkp = (C41634Jkp) obj;
                C41634Jkp c41634Jkp2 = (C41634Jkp) obj2;
                intValue = ((c41634Jkp2.A03 - c41634Jkp2.A06) + 1) * ((c41634Jkp2.A02 - c41634Jkp2.A05) + 1) * ((c41634Jkp2.A01 - c41634Jkp2.A04) + 1);
                intValue2 = ((c41634Jkp.A03 - c41634Jkp.A06) + 1) * ((c41634Jkp.A02 - c41634Jkp.A05) + 1) * ((c41634Jkp.A01 - c41634Jkp.A04) + 1);
                return intValue - intValue2;
            case 1:
                comparableValueOf = Long.valueOf(((ILR) obj).A00);
                comparableValueOf2 = Long.valueOf(((ILR) obj2).A00);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 2:
                comparableValueOf = Integer.valueOf(((AiPageCustomCommand) obj).A00);
                i = ((AiPageCustomCommand) obj2).A00;
                comparableValueOf2 = Integer.valueOf(i);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 3:
                comparableValueOf = Float.valueOf(((C36995Hgk) obj2).A00);
                comparableValueOf2 = Float.valueOf(((C36995Hgk) obj).A00);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 4:
                L02 l022 = (L02) obj;
                l02 = (L02) obj2;
                zA1P = AbstractC41180JdU.A00(l022);
                zA1P2 = AbstractC41180JdU.A00(l02);
                if (zA1P) {
                    int iBGX = l022.BGX();
                    if (iBGX != 56) {
                        i6 = iBGX == 57 ? EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 : 114;
                        i2 = 0;
                        if (zA1P2) {
                        }
                        i5 = 0;
                    }
                    i2 = l022.getInt(i6, 0);
                    if (zA1P2) {
                    }
                    i5 = 0;
                } else {
                    i2 = 0;
                    if (zA1P2) {
                        int iBGX2 = l02.BGX();
                        i3 = 0;
                        if (iBGX2 == 56) {
                            i4 = 114;
                        } else if (iBGX2 == 57) {
                            i4 = EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1;
                        }
                        i5 = l02.getInt(i4, i3);
                    }
                    i5 = 0;
                }
                if (i2 < i5) {
                    return -1;
                }
                if (i2 <= i5) {
                    return zA1P ? !zA1P2 ? 1 : 0 : zA1P2 ? -1 : 0;
                }
                return 1;
            case 5:
                L02 l023 = (L02) obj;
                l02 = (L02) obj2;
                int iBGX3 = l023.BGX();
                zA1P = AnonymousClass001.A1P(iBGX3, 78);
                zA1P2 = AnonymousClass001.A1P(l02.BGX(), 78);
                i2 = 0;
                if (zA1P && iBGX3 == 78) {
                    i2 = l023.getInt(59, 0);
                }
                if (zA1P2) {
                    i3 = 0;
                    if (l02.BGX() == 78) {
                        i4 = 59;
                        i5 = l02.getInt(i4, i3);
                        if (i2 < i5) {
                        }
                    }
                }
                i5 = 0;
                if (i2 < i5) {
                }
                break;
            case 6:
                intValue = AnonymousClass001.A01(((Pair) obj).first);
                intValue2 = AnonymousClass001.A01(((Pair) obj2).first);
                return intValue - intValue2;
            case 7:
                intValue = ((TreeJNI) ((L0S) obj2)).getIntValue(-1019779949);
                intValue2 = ((TreeJNI) ((L0S) obj)).getIntValue(-1019779949);
                return intValue - intValue2;
            case 8:
                intValue = ((TreeJNI) obj).getIntValue(-1019779949);
                intValue2 = ((TreeJNI) obj2).getIntValue(-1019779949);
                return intValue - intValue2;
            case 9:
                comparableValueOf = Integer.valueOf(((MessageReactionCount) obj2).A00);
                i = ((MessageReactionCount) obj).A00;
                comparableValueOf2 = Integer.valueOf(i);
                return C06B.A00(comparableValueOf, comparableValueOf2);
            case 10:
                return C06B.A00((String) ((C03R) obj).first, (String) ((C03R) obj2).first);
            default:
                return 0;
        }
    }
}
