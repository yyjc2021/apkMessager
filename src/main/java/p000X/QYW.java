package p000X;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public final class QYW {
    public static final Pattern A02 = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int A00 = -1;
    public int A01 = -1;

    /* JADX WARN: Removed duplicated region for block: B:27:0x0027 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0062 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(C6OY c6oy) throws NumberFormatException {
        String str;
        Matcher matcher;
        int i = 0;
        while (true) {
            InterfaceC164057lV[] interfaceC164057lVArr = c6oy.A01;
            if (i >= interfaceC164057lVArr.length) {
                return;
            }
            InterfaceC164057lV interfaceC164057lV = interfaceC164057lVArr[i];
            if (interfaceC164057lV instanceof PcM) {
                PcM pcM = (PcM) interfaceC164057lV;
                if ("iTunSMPB".equals(pcM.A00)) {
                    str = pcM.A02;
                    matcher = A02.matcher(str);
                    if (matcher.find()) {
                        continue;
                    } else {
                        try {
                            int i2 = Integer.parseInt(matcher.group(1), 16);
                            int i3 = Integer.parseInt(matcher.group(2), 16);
                            if (i2 > 0 || i3 > 0) {
                                this.A00 = i2;
                                this.A01 = i3;
                                return;
                            }
                        } catch (NumberFormatException unused) {
                            continue;
                        }
                    }
                } else {
                    continue;
                }
            } else if (interfaceC164057lV instanceof PcJ) {
                PcJ pcJ = (PcJ) interfaceC164057lV;
                if (AbstractC93724aA.A00(1025).equals(pcJ.A01) && "iTunSMPB".equals(pcJ.A00)) {
                    str = pcJ.A02;
                    matcher = A02.matcher(str);
                    if (matcher.find()) {
                    }
                }
            } else {
                continue;
            }
            i++;
        }
    }
}
