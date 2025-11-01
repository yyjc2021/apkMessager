package p000X;

import com.facebook.messaging.msys.thread.composer.plugin.replacement.event.ComposerBlockImpressionEvent;
import java.util.List;

/* renamed from: X.9zh */
/* loaded from: classes5.dex */
public abstract class AbstractC210309zh {
    public static final List A00 = AbstractC165647oU.A0l();

    public static final EnumC198489Zf A00(ComposerBlockImpressionEvent composerBlockImpressionEvent) {
        EnumC198489Zf enumC198489Zf = composerBlockImpressionEvent.A01;
        if (enumC198489Zf != null) {
            return enumC198489Zf;
        }
        int i = composerBlockImpressionEvent.A00;
        if (AbstractC210319zi.A00.contains(Integer.valueOf(i))) {
            switch (i) {
                case 13:
                    return EnumC198489Zf.A0F;
                case 14:
                    return EnumC198489Zf.A0G;
                case 15:
                    return EnumC198489Zf.A0I;
                case 16:
                    return EnumC198489Zf.A0E;
                case 17:
                    return EnumC198489Zf.A0H;
            }
        }
        if (i == 12) {
            return EnumC198489Zf.A0B;
        }
        if (i == 1) {
            return EnumC198489Zf.A02;
        }
        if (i == 2) {
            return EnumC198489Zf.A0K;
        }
        if (i == 18) {
            return EnumC198489Zf.A0D;
        }
        return EnumC198489Zf.A0J;
    }
}
