package p000X;

import com.meta.metaai.shared.model.MetaAILoggingParams;

/* renamed from: X.JkY, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41618JkY {
    public C41803Jns A00;
    public J1B A01;
    public MetaAILoggingParams A02;
    public Integer A03;

    public static final EnumC40067Izh A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return EnumC40067Izh.WRITE;
            case 1:
            case 5:
            case 6:
                return EnumC40067Izh.RESPONSE_CARD;
            case 2:
                return EnumC40067Izh.AI_LOOKUP;
            case 3:
            case 4:
                return EnumC40067Izh.AI_VOICE;
            default:
                throw C18N.A16();
        }
    }

    public static final EnumC56836SXz A01(J1B j1b) {
        if (j1b instanceof C39601Irr) {
            return TIM.A00(((C39601Irr) j1b).A00);
        }
        if (j1b instanceof C39602Irs) {
            return AbstractC41151Jd0.A00(((C39602Irs) j1b).A00);
        }
        if (j1b instanceof C39598Iro) {
            int iA0E = AbstractC36436HSr.A0E(((C39598Iro) j1b).A00, 0);
            if (iA0E == 0) {
                return EnumC56836SXz.A0m;
            }
            if (iA0E == 1) {
                return EnumC56836SXz.A0Y;
            }
            throw C18N.A16();
        }
        if (j1b instanceof C39600Irq) {
            int iA0E2 = AbstractC36436HSr.A0E(((C39600Irq) j1b).A00, 0);
            if (iA0E2 == 0) {
                return EnumC56836SXz.A0X;
            }
            if (iA0E2 != 1) {
                throw C18N.A16();
            }
        } else if (j1b instanceof C39599Irp) {
            if (AbstractC36436HSr.A0E(((C39599Irp) j1b).A00, 0) != 0) {
                throw C18N.A16();
            }
        } else if (!(j1b instanceof C39603Irt)) {
            throw C18N.A16();
        }
        return EnumC56836SXz.A0l;
    }
}
