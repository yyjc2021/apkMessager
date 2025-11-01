package p000X;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.meta.metaai.shared.nux.data.MetaAINuxRepository;
import com.meta.metaai.shared.nux.model.MetaAINuxArgs;
import com.meta.metaai.shared.nux.model.MetaAINuxUiConfig;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jcy */
/* loaded from: classes8.dex */
public abstract class AbstractC41149Jcy {
    public static final void A00(Application application, LifecycleOwner lifecycleOwner, AnonymousClass473 anonymousClass473, EnumC39908Iwr enumC39908Iwr, Function1 function1) {
        C24750yX.A0G(application, 0);
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner);
        MetaAINuxRepository metaAINuxRepository = new MetaAINuxRepository(application, anonymousClass473);
        C40218J5h c40218J5h = new C40218J5h();
        c40218J5h.A00 = application;
        c40218J5h.A01 = anonymousClass473;
        c40218J5h.A04 = lifecycleScope;
        c40218J5h.A03 = enumC39908Iwr;
        c40218J5h.A02 = metaAINuxRepository;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (MetaAINuxRepository.A00(metaAINuxRepository).getBoolean(MetaAINuxRepository.A02(enumC39908Iwr), false)) {
            AbstractC165617oR.A1Z(function1, false);
        } else {
            AbstractC42681u7.A02(null, null, new C43326KdT(c40218J5h, null, function1, false), c40218J5h.A04, 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x009c A[Catch: all -> 0x00be, TryCatch #0 {, blocks: (B:44:0x0008, B:46:0x000c, B:48:0x002d, B:50:0x0035, B:51:0x0037, B:54:0x003e, B:55:0x0046, B:56:0x0049, B:57:0x004d, B:58:0x004e, B:67:0x0083, B:68:0x0087, B:70:0x009c, B:71:0x009e, B:59:0x0054, B:60:0x005a, B:61:0x0060, B:62:0x0066, B:63:0x0069, B:64:0x006f, B:65:0x0075, B:66:0x007e, B:72:0x00b6), top: B:79:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(Context context, AnonymousClass473 anonymousClass473, MetaAINuxArgs metaAINuxArgs, Function1 function1) {
        Context context2;
        String strA0t;
        AbstractC93754aD.A1K(context, metaAINuxArgs);
        synchronized (C39655Isj.A07) {
            if (!C39655Isj.A06) {
                C39655Isj c39655Isj = new C39655Isj(context, anonymousClass473);
                c39655Isj.A02 = metaAINuxArgs;
                c39655Isj.A05 = function1;
                EnumC39955Ixc enumC39955Ixc = EnumC39955Ixc.A02;
                c39655Isj.A00 = enumC39955Ixc;
                int i = 2132026856;
                String strA0t2 = C18N.A0t(context, 2132026856);
                c39655Isj.A04 = strA0t2;
                c39655Isj.A01 = AbstractC33121bL.A05("IMPLEMENTATION").A00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                MetaAINuxArgs metaAINuxArgs2 = c39655Isj.A02;
                MetaAINuxUiConfig metaAINuxUiConfig = metaAINuxArgs2.A02;
                if (metaAINuxUiConfig.A01) {
                    enumC39955Ixc = EnumC39955Ixc.A03;
                }
                c39655Isj.A00 = enumC39955Ixc;
                String str = metaAINuxUiConfig.A00;
                if (str == null) {
                    str = strA0t2;
                }
                c39655Isj.A04 = str;
                switch (metaAINuxArgs2.A01.ordinal()) {
                    case 0:
                        context2 = ((AbstractC41978Jt9) c39655Isj).A00;
                        i = 2132026511;
                        strA0t = C18N.A0t(context2, i);
                        EnumC39955Ixc enumC39955Ixc2 = c39655Isj.A00;
                        MetaAINuxUiConfig metaAINuxUiConfig2 = metaAINuxArgs2.A02;
                        c39655Isj.A0C(AbstractC41150Jcz.A01(enumC39955Ixc2, strA0t, metaAINuxUiConfig2.A04));
                        EnumC39955Ixc enumC39955Ixc3 = c39655Isj.A00;
                        AbstractC41978Jt9.A07(null, c39655Isj, AbstractC41150Jcz.A00(((AbstractC41978Jt9) c39655Isj).A00, metaAINuxArgs2.A0A ? EnumC36980HgU.A04 : null, enumC39955Ixc3, C43765Kkn.A03(c39655Isj, 40), metaAINuxUiConfig2.A02), "MetaAINuxScreen", C43984Kob.A00(c39655Isj, 46));
                        C39655Isj.A06 = true;
                        break;
                    case 1:
                        context2 = ((AbstractC41978Jt9) c39655Isj).A00;
                        i = 2132026703;
                        strA0t = C18N.A0t(context2, i);
                        EnumC39955Ixc enumC39955Ixc22 = c39655Isj.A00;
                        MetaAINuxUiConfig metaAINuxUiConfig22 = metaAINuxArgs2.A02;
                        c39655Isj.A0C(AbstractC41150Jcz.A01(enumC39955Ixc22, strA0t, metaAINuxUiConfig22.A04));
                        EnumC39955Ixc enumC39955Ixc32 = c39655Isj.A00;
                        if (metaAINuxArgs2.A0A) {
                        }
                        AbstractC41978Jt9.A07(null, c39655Isj, AbstractC41150Jcz.A00(((AbstractC41978Jt9) c39655Isj).A00, metaAINuxArgs2.A0A ? EnumC36980HgU.A04 : null, enumC39955Ixc32, C43765Kkn.A03(c39655Isj, 40), metaAINuxUiConfig22.A02), "MetaAINuxScreen", C43984Kob.A00(c39655Isj, 46));
                        C39655Isj.A06 = true;
                        break;
                    case 2:
                    case 3:
                    case 6:
                        context2 = ((AbstractC41978Jt9) c39655Isj).A00;
                        strA0t = C18N.A0t(context2, i);
                        EnumC39955Ixc enumC39955Ixc222 = c39655Isj.A00;
                        MetaAINuxUiConfig metaAINuxUiConfig222 = metaAINuxArgs2.A02;
                        c39655Isj.A0C(AbstractC41150Jcz.A01(enumC39955Ixc222, strA0t, metaAINuxUiConfig222.A04));
                        EnumC39955Ixc enumC39955Ixc322 = c39655Isj.A00;
                        if (metaAINuxArgs2.A0A) {
                        }
                        AbstractC41978Jt9.A07(null, c39655Isj, AbstractC41150Jcz.A00(((AbstractC41978Jt9) c39655Isj).A00, metaAINuxArgs2.A0A ? EnumC36980HgU.A04 : null, enumC39955Ixc322, C43765Kkn.A03(c39655Isj, 40), metaAINuxUiConfig222.A02), "MetaAINuxScreen", C43984Kob.A00(c39655Isj, 46));
                        C39655Isj.A06 = true;
                        break;
                    case 4:
                        context2 = ((AbstractC41978Jt9) c39655Isj).A00;
                        i = 2132026527;
                        strA0t = C18N.A0t(context2, i);
                        EnumC39955Ixc enumC39955Ixc2222 = c39655Isj.A00;
                        MetaAINuxUiConfig metaAINuxUiConfig2222 = metaAINuxArgs2.A02;
                        c39655Isj.A0C(AbstractC41150Jcz.A01(enumC39955Ixc2222, strA0t, metaAINuxUiConfig2222.A04));
                        EnumC39955Ixc enumC39955Ixc3222 = c39655Isj.A00;
                        if (metaAINuxArgs2.A0A) {
                        }
                        AbstractC41978Jt9.A07(null, c39655Isj, AbstractC41150Jcz.A00(((AbstractC41978Jt9) c39655Isj).A00, metaAINuxArgs2.A0A ? EnumC36980HgU.A04 : null, enumC39955Ixc3222, C43765Kkn.A03(c39655Isj, 40), metaAINuxUiConfig2222.A02), "MetaAINuxScreen", C43984Kob.A00(c39655Isj, 46));
                        C39655Isj.A06 = true;
                        break;
                    case 5:
                        context2 = ((AbstractC41978Jt9) c39655Isj).A00;
                        i = 2132026519;
                        strA0t = C18N.A0t(context2, i);
                        EnumC39955Ixc enumC39955Ixc22222 = c39655Isj.A00;
                        MetaAINuxUiConfig metaAINuxUiConfig22222 = metaAINuxArgs2.A02;
                        c39655Isj.A0C(AbstractC41150Jcz.A01(enumC39955Ixc22222, strA0t, metaAINuxUiConfig22222.A04));
                        EnumC39955Ixc enumC39955Ixc32222 = c39655Isj.A00;
                        if (metaAINuxArgs2.A0A) {
                        }
                        AbstractC41978Jt9.A07(null, c39655Isj, AbstractC41150Jcz.A00(((AbstractC41978Jt9) c39655Isj).A00, metaAINuxArgs2.A0A ? EnumC36980HgU.A04 : null, enumC39955Ixc32222, C43765Kkn.A03(c39655Isj, 40), metaAINuxUiConfig22222.A02), "MetaAINuxScreen", C43984Kob.A00(c39655Isj, 46));
                        C39655Isj.A06 = true;
                        break;
                    case 7:
                        C39655Isj.A06 = true;
                        break;
                    case 8:
                        context2 = ((AbstractC41978Jt9) c39655Isj).A00;
                        i = 2132026600;
                        strA0t = C18N.A0t(context2, i);
                        EnumC39955Ixc enumC39955Ixc222222 = c39655Isj.A00;
                        MetaAINuxUiConfig metaAINuxUiConfig222222 = metaAINuxArgs2.A02;
                        c39655Isj.A0C(AbstractC41150Jcz.A01(enumC39955Ixc222222, strA0t, metaAINuxUiConfig222222.A04));
                        EnumC39955Ixc enumC39955Ixc322222 = c39655Isj.A00;
                        if (metaAINuxArgs2.A0A) {
                        }
                        AbstractC41978Jt9.A07(null, c39655Isj, AbstractC41150Jcz.A00(((AbstractC41978Jt9) c39655Isj).A00, metaAINuxArgs2.A0A ? EnumC36980HgU.A04 : null, enumC39955Ixc322222, C43765Kkn.A03(c39655Isj, 40), metaAINuxUiConfig222222.A02), "MetaAINuxScreen", C43984Kob.A00(c39655Isj, 46));
                        C39655Isj.A06 = true;
                        break;
                    case 9:
                    case 12:
                        context2 = ((AbstractC41978Jt9) c39655Isj).A00;
                        i = 2132026827;
                        strA0t = C18N.A0t(context2, i);
                        EnumC39955Ixc enumC39955Ixc2222222 = c39655Isj.A00;
                        MetaAINuxUiConfig metaAINuxUiConfig2222222 = metaAINuxArgs2.A02;
                        c39655Isj.A0C(AbstractC41150Jcz.A01(enumC39955Ixc2222222, strA0t, metaAINuxUiConfig2222222.A04));
                        EnumC39955Ixc enumC39955Ixc3222222 = c39655Isj.A00;
                        if (metaAINuxArgs2.A0A) {
                        }
                        AbstractC41978Jt9.A07(null, c39655Isj, AbstractC41150Jcz.A00(((AbstractC41978Jt9) c39655Isj).A00, metaAINuxArgs2.A0A ? EnumC36980HgU.A04 : null, enumC39955Ixc3222222, C43765Kkn.A03(c39655Isj, 40), metaAINuxUiConfig2222222.A02), "MetaAINuxScreen", C43984Kob.A00(c39655Isj, 46));
                        C39655Isj.A06 = true;
                        break;
                    case 10:
                        C24750yX.A0G(((AbstractC41978Jt9) c39655Isj).A01, 0);
                        strA0t = "";
                        EnumC39955Ixc enumC39955Ixc22222222 = c39655Isj.A00;
                        MetaAINuxUiConfig metaAINuxUiConfig22222222 = metaAINuxArgs2.A02;
                        c39655Isj.A0C(AbstractC41150Jcz.A01(enumC39955Ixc22222222, strA0t, metaAINuxUiConfig22222222.A04));
                        EnumC39955Ixc enumC39955Ixc32222222 = c39655Isj.A00;
                        if (metaAINuxArgs2.A0A) {
                        }
                        AbstractC41978Jt9.A07(null, c39655Isj, AbstractC41150Jcz.A00(((AbstractC41978Jt9) c39655Isj).A00, metaAINuxArgs2.A0A ? EnumC36980HgU.A04 : null, enumC39955Ixc32222222, C43765Kkn.A03(c39655Isj, 40), metaAINuxUiConfig22222222.A02), "MetaAINuxScreen", C43984Kob.A00(c39655Isj, 46));
                        C39655Isj.A06 = true;
                        break;
                    case 11:
                        context2 = ((AbstractC41978Jt9) c39655Isj).A00;
                        i = 2132019219;
                        strA0t = C18N.A0t(context2, i);
                        EnumC39955Ixc enumC39955Ixc222222222 = c39655Isj.A00;
                        MetaAINuxUiConfig metaAINuxUiConfig222222222 = metaAINuxArgs2.A02;
                        c39655Isj.A0C(AbstractC41150Jcz.A01(enumC39955Ixc222222222, strA0t, metaAINuxUiConfig222222222.A04));
                        EnumC39955Ixc enumC39955Ixc322222222 = c39655Isj.A00;
                        if (metaAINuxArgs2.A0A) {
                        }
                        AbstractC41978Jt9.A07(null, c39655Isj, AbstractC41150Jcz.A00(((AbstractC41978Jt9) c39655Isj).A00, metaAINuxArgs2.A0A ? EnumC36980HgU.A04 : null, enumC39955Ixc322222222, C43765Kkn.A03(c39655Isj, 40), metaAINuxUiConfig222222222.A02), "MetaAINuxScreen", C43984Kob.A00(c39655Isj, 46));
                        C39655Isj.A06 = true;
                        break;
                    default:
                        throw C18N.A16();
                }
            }
        }
    }
}
