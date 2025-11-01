package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.threadview.model.inlineentity.InlineEntityMetadata;
import com.facebook.xapp.messaging.threadview.model.inlineentity.aibot.task.ContextualMessageInlineEntity;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.7qo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C166777qo implements InterfaceC30162EAw {
    public final Context A00;
    public final FbUserSession A01;
    public final ThreadKey A02;
    public final Function1 A03;
    public final C78O A04;
    public final C143036mS A05;
    public final C45401z8 A06;
    public final InterfaceC90084Ig A07;

    public C166777qo(Context context, FbUserSession fbUserSession, C78O c78o, C143036mS c143036mS, C45401z8 c45401z8, ThreadKey threadKey, InterfaceC90084Ig interfaceC90084Ig, Function1 function1) {
        C24750yX.A0G(c78o, 3);
        C24750yX.A0G(c45401z8, 5);
        C24750yX.A0G(c143036mS, 6);
        this.A02 = threadKey;
        this.A01 = fbUserSession;
        this.A04 = c78o;
        this.A00 = context;
        this.A06 = c45401z8;
        this.A05 = c143036mS;
        this.A07 = interfaceC90084Ig;
        this.A03 = function1;
    }

    @Override // p000X.InterfaceC30162EAw
    public /* synthetic */ Float AMW() {
        return null;
    }

    @Override // p000X.InterfaceC30162EAw
    public /* synthetic */ CharSequence BIX(Context context, MigColorScheme migColorScheme, InterfaceC21908AcS interfaceC21908AcS) {
        return null;
    }

    @Override // p000X.InterfaceC30162EAw
    public int BIe(InterfaceC21908AcS interfaceC21908AcS) {
        return 2132026756;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00fe  */
    @Override // p000X.InterfaceC30162EAw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BZX(InterfaceC21908AcS interfaceC21908AcS) {
        Boolean boolValueOf;
        Map map;
        Collection collectionValues;
        C24750yX.A0G(interfaceC21908AcS, 0);
        C78O c78o = this.A04;
        FbUserSession fbUserSession = this.A01;
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(2378184745403686488L)) {
            C02M.A05("TaskRemindersAndSubscriptionsMustacheModel.isNeeded.impressionCountBlock", -1699428173);
            C45401z8 c45401z8 = this.A06;
            int iA00 = C45401z8.A00(c45401z8, "meta_ai_task_mustache_impression_count");
            C02M.A00(-2017505880);
            if (iA00 <= ((int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72623211166106920L))) {
                long jA01 = C45401z8.A01(c45401z8, "meta_ai_task_mustache_last_impression_time");
                if (((C0Js) c45401z8.A01.A00.get()).now() - jA01 > 86400000 || jA01 == 0) {
                    C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
                    InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
                    if (C24750yX.areEqual(((AbstractC187088rA) interfaceC164647mX).A05.A06, ((FbUserSessionImpl) fbUserSession).A02) && !C6EI.A09(interfaceC164647mX) && C6EI.A0F(interfaceC164647mX)) {
                        ThreadKey threadKey = this.A02;
                        if (c78o.A01(fbUserSession, threadKey, c131016Ek.A01.A00)) {
                            InlineEntityMetadata inlineEntityMetadata = (InlineEntityMetadata) interfaceC164647mX.B09(C130016Aa.A00);
                            if (inlineEntityMetadata == null || (map = inlineEntityMetadata.A00) == null || (collectionValues = map.values()) == null) {
                                boolValueOf = null;
                            } else {
                                boolean z = false;
                                if (!collectionValues.isEmpty()) {
                                    Iterator it = collectionValues.iterator();
                                    loop0: while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        List list = (List) it.next();
                                        if (!(list instanceof Collection) || !list.isEmpty()) {
                                            Iterator it2 = list.iterator();
                                            while (it2.hasNext()) {
                                                if (it2.next() instanceof ContextualMessageInlineEntity) {
                                                    z = true;
                                                    break loop0;
                                                }
                                            }
                                        }
                                    }
                                }
                                boolValueOf = Boolean.valueOf(z);
                            }
                            if (C24750yX.areEqual(boolValueOf, true)) {
                                Context context = this.A00;
                                if (!AbstractC31971Xk.A00(context)) {
                                    boolean z2 = AbstractC40721qH.A00(context);
                                    if (C78O.A00(fbUserSession, threadKey, true, z2, false, false)) {
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC30162EAw
    public void CGa(InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        C27834D8r c27834D8r = (C27834D8r) C272118f.A01(69309);
        ThreadKey threadKey = this.A02;
        C27834D8r.A01(EnumC26019CNt.MUSTACHE_TEXT, threadKey, c27834D8r, null, null);
        C0X0 c0x0BjJ = this.A07.BjJ();
        if (c0x0BjJ != null) {
            this.A05.A0M(this.A00, c0x0BjJ, C2ON.A0s, threadKey, new C22398Aky(40, interfaceC21908AcS, this), AY2.A00);
        }
    }

    @Override // p000X.InterfaceC30162EAw
    public void CeP(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0I(fbUserSession, interfaceC21908AcS);
        C45401z8.A09(this.A06, "meta_ai_task_mustache_impression_count", "meta_ai_task_mustache_last_impression_time");
        ((C27834D8r) C272118f.A01(69309)).A02(null, EnumC26019CNt.MUSTACHE_TEXT, this.A02, null, null, AbstractC165607oQ.A0w(interfaceC21908AcS).A08);
    }

    @Override // p000X.InterfaceC30162EAw
    public boolean D9B() {
        return false;
    }
}
