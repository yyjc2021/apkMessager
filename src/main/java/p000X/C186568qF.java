package p000X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.StateListDrawable;
import androidx.fragment.app.Fragment;
import androidx.window.extensions.core.util.function.Consumer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.messaging.business.plugins.p2bdifferentiation.titlebarsubtitlecomponent.BusinessChatTitleBarSubtitleComponentImpl;
import com.facebook.messaging.composer.avatar.StickerSuggestionsController;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiEntryPointEvent;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.threadview.model.aibotforwarded.AiForwardedMetadata;
import com.facebook.xapp.messaging.threadview.model.highlightstab.HighlightsTabMetadata;
import com.facebook.xapp.messaging.threadview.model.note.NoteMetadata;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import com.mapbox.mapboxsdk.C0424R;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8qF */
/* loaded from: classes5.dex */
public final class C186568qF extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f439$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186568qF(Object obj, int i) {
        super(0);
        this.f439$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:223:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x026f  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Long lA0g;
        String str;
        Long lA0g2;
        String str2;
        boolean zEquals;
        Class<?> clsLoadClass;
        boolean z;
        Class<?> clsLoadClass2;
        Class<?>[] clsArr;
        Method method;
        Method method2;
        Class<?> clsA00;
        C1282762f c1282762f;
        InterfaceC22548AnS interfaceC22548AnS;
        Integer num;
        switch (this.f439$t) {
            case 0:
                Class<?> clsLoadClass3 = ((C8IW) this.A00).A00.loadClass("androidx.window.extensions.WindowExtensionsProvider");
                C24750yX.A0C(clsLoadClass3);
                return clsLoadClass3;
            case 1:
                ClassLoader classLoader = ((C8IW) this.A00).A00;
                Class<?> clsLoadClass4 = classLoader.loadClass("androidx.window.extensions.WindowExtensionsProvider");
                C24750yX.A0C(clsLoadClass4);
                method2 = clsLoadClass4.getDeclaredMethod("getWindowExtensions", null);
                clsA00 = classLoader.loadClass("androidx.window.extensions.WindowExtensions");
                C24750yX.A0C(clsA00);
                C24750yX.A0C(method2);
                if (method2.getReturnType().equals(clsA00)) {
                    zEquals = Modifier.isPublic(method2.getModifiers());
                    if (!zEquals) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
                z = false;
                return Boolean.valueOf(z);
            case 2:
                C175728Ib c175728Ib = (C175728Ib) this.A00;
                return BigInteger.valueOf(c175728Ib.A00).shiftLeft(32).or(BigInteger.valueOf(c175728Ib.A01)).shiftLeft(32).or(BigInteger.valueOf(c175728Ib.A02));
            case 3:
                Class<?> clsLoadClass5 = ((C8IV) this.A00).A02.loadClass("androidx.window.extensions.layout.FoldingFeature");
                C24750yX.A0C(clsLoadClass5);
                Method method3 = clsLoadClass5.getMethod("getBounds", null);
                Method method4 = clsLoadClass5.getMethod("getType", null);
                method2 = clsLoadClass5.getMethod("getState", null);
                C24750yX.A0C(method3);
                if (method3.getReturnType().equals(AbstractC069308o.A00(new C08O(Rect.class))) && Modifier.isPublic(method3.getModifiers())) {
                    C24750yX.A0C(method4);
                    Class cls = Integer.TYPE;
                    if (method4.getReturnType().equals(AbstractC069308o.A00(new C08O(cls))) && Modifier.isPublic(method4.getModifiers())) {
                        C24750yX.A0C(method2);
                        clsA00 = AbstractC069308o.A00(new C08O(cls));
                        if (method2.getReturnType().equals(clsA00)) {
                        }
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case 4:
                C8IV c8iv = (C8IV) this.A00;
                try {
                    clsLoadClass = c8iv.A01.A00.loadClass("java.util.function.Consumer");
                    C24750yX.A0C(clsLoadClass);
                } catch (ClassNotFoundException unused) {
                    clsLoadClass = null;
                }
                z = false;
                if (clsLoadClass != null) {
                    clsLoadClass2 = c8iv.A02.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                    C24750yX.A0C(clsLoadClass2);
                    clsArr = new Class[2];
                    clsArr[0] = Activity.class;
                    clsArr[1] = clsLoadClass;
                    method = clsLoadClass2.getMethod("addWindowLayoutInfoListener", clsArr);
                    Method method5 = clsLoadClass2.getMethod("removeWindowLayoutInfoListener", clsLoadClass);
                    C24750yX.A0C(method);
                    if (Modifier.isPublic(method.getModifiers())) {
                        C24750yX.A0C(method5);
                        if (Modifier.isPublic(method5.getModifiers())) {
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 5:
                clsLoadClass2 = ((C8IV) this.A00).A02.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                C24750yX.A0C(clsLoadClass2);
                clsArr = new Class[2];
                z = false;
                clsArr[0] = Context.class;
                clsLoadClass = Consumer.class;
                clsArr[1] = clsLoadClass;
                method = clsLoadClass2.getMethod("addWindowLayoutInfoListener", clsArr);
                Method method52 = clsLoadClass2.getMethod("removeWindowLayoutInfoListener", clsLoadClass);
                C24750yX.A0C(method);
                if (Modifier.isPublic(method.getModifiers())) {
                }
                return Boolean.valueOf(z);
            case 6:
                C8IV c8iv2 = (C8IV) this.A00;
                Class<?> clsLoadClass6 = c8iv2.A00.A00.loadClass("androidx.window.extensions.WindowExtensions");
                C24750yX.A0C(clsLoadClass6);
                Method method6 = clsLoadClass6.getMethod("getWindowLayoutComponent", null);
                Class<?> clsLoadClass7 = c8iv2.A02.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                C24750yX.A0C(clsLoadClass7);
                C24750yX.A0C(method6);
                if (Modifier.isPublic(method6.getModifiers())) {
                    zEquals = method6.getReturnType().equals(clsLoadClass7);
                    if (!zEquals) {
                    }
                    return Boolean.valueOf(z);
                }
                z = false;
                return Boolean.valueOf(z);
            case 7:
                List listAlF = ((C174528Cw) this.A00).AlF();
                ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(listAlF, 10));
                Iterator it = listAlF.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C8DG((C174978Eu) it.next()));
                }
                return arrayList;
            case 8:
            case 9:
            case 10:
            default:
                FbUserSession fbUserSession = C19p.A07;
                C8EQ c8eq = (C8EQ) this.A00;
                FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) c8eq.A03.A00.get());
                C8ES c8es = new C8ES((C8ER) c8eq.A02.A00.get());
                c8es.A01 = fbUserSessionA06;
                c8es.A01((C174888Ek) c8eq.A05.getValue(), ((C8EV) c8eq.A01.A00.get()).A02());
                return c8es.A00();
            case 11:
                return new C8Hn((C8HU) this.A00);
            case 12:
                AbstractC272018e.A05(67686);
                return new C141316jM(((AvatarConfigRepository) this.A00).A01);
            case 13:
                return new C140556hq(((C141316jM) this.A00).A02);
            case 14:
                C2CA c2ca = new C2CA();
                Object obj = ((C1076253p) this.A00).A00.get();
                C24750yX.A0C(obj);
                c2ca.A05 = new C5K8(false, ((Boolean) obj).booleanValue());
                return new C2C8(c2ca);
            case 15:
                C2CA c2ca2 = new C2CA();
                Object obj2 = ((C1076253p) this.A00).A00.get();
                C24750yX.A0C(obj2);
                c2ca2.A05 = new C5K8(true, AnonymousClass001.A1U(obj2));
                return new C2C8(c2ca2);
            case 16:
                Object objInvoke = ((Function0) this.A00).invoke();
                C1075453g c1075453g = new C1075453g();
                c1075453g.A00 = objInvoke;
                return c1075453g;
            case 17:
                return new C45441zC(this.A00);
            case 18:
                C120825ml c120825ml = (C120825ml) this.A00;
                return C120825ml.A06(c120825ml.A03, c120825ml.A04, c120825ml.A00, c120825ml.A02, c120825ml.A01);
            case 19:
                int iA06 = AbstractC43351vP.A06(((C168627uX) this.A00).A00, 204);
                StateListDrawable stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(new int[]{R.attr.state_pressed}, new ColorDrawable(iA06));
                return stateListDrawable;
            case 20:
                C1512972b c1512972b = (C1512972b) this.A00;
                return new C168807us(c1512972b.A00, c1512972b.A05);
            case 21:
                final C1512972b c1512972b2 = (C1512972b) this.A00;
                return new C4H5() { // from class: X.7ur
                    @Override // p000X.C4H5
                    public final void ARf(ComposerEvent composerEvent) {
                        C24750yX.A0G(composerEvent, 0);
                        AbstractC167517se.A02(c1512972b2.A05, composerEvent);
                    }
                };
            case 22:
                C1512972b c1512972b3 = (C1512972b) this.A00;
                C137236bs c137236bs = c1512972b3.A05;
                String string = c1512972b3.A0B.getText().toString();
                AbstractC167517se.A02(c137236bs, new WriteWithAiEntryPointEvent(C70z.A07, string, string, 0, string.length(), false));
                return C0Es.A00;
            case 23:
                return new C62952t3(this.A00, 5);
            case 24:
                return new C22424AlO(this.A00, 1);
            case 25:
                return new C62952t3(this.A00, 6);
            case 26:
                C166467qJ c166467qJ = (C166467qJ) this.A00;
                final Context context = c166467qJ.A00;
                final boolean zA00 = AbstractC31971Xk.A00(context);
                final FbUserSession fbUserSession2 = c166467qJ.A01;
                InterfaceC22233AiB interfaceC22233AiB = new InterfaceC22233AiB(fbUserSession2, context) { // from class: X.7wV
                    public final Context A00;
                    public final FbUserSession A01;
                    public final Integer A03 = C0RG.A04;
                    public final EnumC78663l7 A02 = EnumC78663l7.A19;

                    {
                        this.A01 = fbUserSession2;
                        this.A00 = context;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public boolean Adm() {
                        return true;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public Integer Av2() {
                        return this.A03;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public EnumC78663l7 Avx() {
                        return this.A02;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public /* synthetic */ int BEc(Context context2, InterfaceC22179Ah8 interfaceC22179Ah8, InterfaceC164647mX interfaceC164647mX) {
                        C18P.A1J(context2, interfaceC22179Ah8);
                        return interfaceC22179Ah8.BEe(context2);
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public CharSequence BEd(InterfaceC21908AcS interfaceC21908AcS) {
                        return "";
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                        C24750yX.A0G(interfaceC21908AcS, 0);
                        return false;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public void C7B() {
                        C22710AqA c22710AqAA00 = ((C22711AqC) C272118f.A01(83094)).A00(this.A00);
                        synchronized (c22710AqAA00) {
                            C22710AqA.A08(c22710AqAA00, C29874Dzt.A00, 1, 17, C22710AqA.A00(c22710AqAA00));
                        }
                    }
                };
                C169777wW c169777wW = new C169777wW(EnumC78663l7.A19);
                C169787wX c169787wX = new C169787wX(EnumC78663l7.A0a);
                final EnumC78663l7 enumC78663l7 = EnumC78663l7.A0Z;
                final InterfaceC90084Ig interfaceC90084Ig = c166467qJ.A04;
                InterfaceC22233AiB interfaceC22233AiB2 = new InterfaceC22233AiB(context, fbUserSession2, enumC78663l7, interfaceC90084Ig) { // from class: X.7wY
                    public final Context A01;
                    public final FbUserSession A02;
                    public final EnumC78663l7 A03;
                    public final InterfaceC90084Ig A04;
                    public final C273418w A00 = C273518x.A00(67762);
                    public final Integer A05 = C0RG.A1O;

                    {
                        this.A03 = enumC78663l7;
                        this.A01 = context;
                        this.A04 = interfaceC90084Ig;
                        this.A02 = fbUserSession2;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public boolean Adm() {
                        return false;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public Integer Av2() {
                        return this.A05;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public EnumC78663l7 Avx() {
                        return this.A03;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public /* synthetic */ int BEc(Context context2, InterfaceC22179Ah8 interfaceC22179Ah8, InterfaceC164647mX interfaceC164647mX) {
                        C18P.A1J(context2, interfaceC22179Ah8);
                        return interfaceC22179Ah8.BEe(context2);
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public CharSequence BEd(InterfaceC21908AcS interfaceC21908AcS) {
                        C24750yX.A0G(interfaceC21908AcS, 0);
                        Context context2 = this.A01;
                        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                        InterfaceC90084Ig interfaceC90084Ig2 = this.A04;
                        C24750yX.A0G(interfaceC164647mX, 1);
                        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                        boolean z2 = abstractC187088rA.A0F;
                        C5W0 c5w0 = abstractC187088rA.A05;
                        String str3 = c5w0.A08;
                        if (str3 == null) {
                            str3 = c5w0.A07;
                            C24750yX.A0C(str3);
                        }
                        return AbstractC26270Caf.A00(context2, interfaceC90084Ig2.BjJ(), str3, z2);
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                        C24750yX.A0G(interfaceC21908AcS, 0);
                        AiForwardedMetadata aiForwardedMetadata = (AiForwardedMetadata) ((C131016Ek) interfaceC21908AcS).A00.B09(C5WW.A00);
                        return aiForwardedMetadata != null && aiForwardedMetadata.A01 && C18N.A1X(C273418w.A09(this.A00), 36326296518679582L);
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public /* synthetic */ void C7B() {
                    }
                };
                C169807wZ c169807wZ = new C169807wZ(enumC78663l7);
                final ThreadKey threadKey = c166467qJ.A03;
                boolean zA18 = threadKey.A18();
                C21381AKh c21381AKh = zA18 ? new C21381AKh(fbUserSession2, context) : null;
                InterfaceC22233AiB interfaceC22233AiB3 = new InterfaceC22233AiB() { // from class: X.7wa
                    public final Integer A00 = C0RG.A0N;

                    @Override // p000X.InterfaceC22233AiB
                    public boolean Adm() {
                        return true;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public Integer Av2() {
                        return this.A00;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public /* synthetic */ EnumC78663l7 Avx() {
                        return null;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public /* synthetic */ int BEc(Context context2, InterfaceC22179Ah8 interfaceC22179Ah8, InterfaceC164647mX interfaceC164647mX) {
                        C18P.A1J(context2, interfaceC22179Ah8);
                        return interfaceC22179Ah8.BEe(context2);
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public /* bridge */ /* synthetic */ CharSequence BEd(InterfaceC21908AcS interfaceC21908AcS) {
                        InterfaceC118405he interfaceC118405heB09 = AbstractC165627oS.A11(interfaceC21908AcS).A00.B09(C1298369i.A00);
                        if (interfaceC118405heB09 != null) {
                            return ((C6m0) interfaceC118405heB09).A01;
                        }
                        throw C18N.A0j();
                    }

                    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
                    @Override // p000X.InterfaceC22233AiB
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                        boolean z2;
                        String str3;
                        C24750yX.A0G(interfaceC21908AcS, 0);
                        C6m0 c6m0 = (C6m0) ((C131016Ek) interfaceC21908AcS).A00.B09(C1298369i.A00);
                        if (c6m0 == null || (str3 = c6m0.A01) == null) {
                            z2 = true;
                        } else {
                            boolean zA0Q = AbstractC18130li.A0Q(str3);
                            z2 = false;
                            if (zA0Q) {
                            }
                        }
                        return !z2;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public /* synthetic */ void C7B() {
                    }
                };
                InterfaceC22233AiB interfaceC22233AiB4 = new InterfaceC22233AiB(enumC78663l7) { // from class: X.7wb
                    public final EnumC78663l7 A00;
                    public final Integer A01 = C0RG.A0E;

                    {
                        this.A00 = enumC78663l7;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public boolean Adm() {
                        return false;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public Integer Av2() {
                        return this.A01;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public EnumC78663l7 Avx() {
                        return this.A00;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public /* synthetic */ int BEc(Context context2, InterfaceC22179Ah8 interfaceC22179Ah8, InterfaceC164647mX interfaceC164647mX) {
                        C18P.A1J(context2, interfaceC22179Ah8);
                        return interfaceC22179Ah8.BEe(context2);
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public /* bridge */ /* synthetic */ CharSequence BEd(InterfaceC21908AcS interfaceC21908AcS) {
                        InterfaceC118405he interfaceC118405heB09 = AbstractC165627oS.A11(interfaceC21908AcS).A00.B09(C68M.A00);
                        if (interfaceC118405heB09 != null) {
                            return ((C9IO) interfaceC118405heB09).A00;
                        }
                        throw C18N.A0j();
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                        C24750yX.A0G(interfaceC21908AcS, 0);
                        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                        return (interfaceC164647mX.B09(C68K.A00) == null || interfaceC164647mX.B09(C68M.A00) == null) ? false : true;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public /* synthetic */ void C7B() {
                    }
                };
                C169837wc c169837wc = new C169837wc(null, false);
                InterfaceC22233AiB c140546hp = threadKey.A11() ? new C140546hp(c166467qJ.A06) : (threadKey.A1H() || threadKey.A1P()) ? new C140536ho(context) : threadKey.A1C() ? new C140526hn(null, null, true) : null;
                C169847wd c169847wd = new C169847wd(false);
                InterfaceC22233AiB interfaceC22233AiB5 = new InterfaceC22233AiB(context) { // from class: X.7we
                    public final Context A00;
                    public final Integer A01 = C0RG.A0B;

                    {
                        this.A00 = context;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public boolean Adm() {
                        return true;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public Integer Av2() {
                        return this.A01;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public /* synthetic */ EnumC78663l7 Avx() {
                        return null;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public /* synthetic */ int BEc(Context context2, InterfaceC22179Ah8 interfaceC22179Ah8, InterfaceC164647mX interfaceC164647mX) {
                        C18P.A1J(context2, interfaceC22179Ah8);
                        return interfaceC22179Ah8.BEe(context2);
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public /* bridge */ /* synthetic */ CharSequence BEd(InterfaceC21908AcS interfaceC21908AcS) {
                        return C18N.A0t(this.A00, 2132030545);
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                        C24750yX.A0G(interfaceC21908AcS, 0);
                        return ((C131016Ek) interfaceC21908AcS).A00.B09(C1295868j.A00) != null;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public /* synthetic */ void C7B() {
                    }
                };
                C0M4 c0m4 = c166467qJ.A02.A00;
                return new C169907wj(AbstractC061004r.A0C(new InterfaceC22233AiB[]{interfaceC22233AiB, c169777wW, c169787wX, interfaceC22233AiB2, c169807wZ, c21381AKh, interfaceC22233AiB3, interfaceC22233AiB4, c169837wc, c140546hp, c169847wd, interfaceC22233AiB5, new C169867wf(context, fbUserSession2, threadKey, (C149226xN) c0m4.get()), new InterfaceC22233AiB(context, fbUserSession2, threadKey, zA00) { // from class: X.7wg
                    public final Context A00;
                    public final FbUserSession A01;
                    public final ThreadKey A02;
                    public final Integer A03 = C0RG.A0u;
                    public final boolean A04;

                    {
                        this.A00 = context;
                        this.A01 = fbUserSession2;
                        this.A02 = threadKey;
                        this.A04 = zA00;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public boolean Adm() {
                        return false;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public Integer Av2() {
                        return this.A03;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public /* synthetic */ EnumC78663l7 Avx() {
                        return null;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public /* synthetic */ int BEc(Context context2, InterfaceC22179Ah8 interfaceC22179Ah8, InterfaceC164647mX interfaceC164647mX) {
                        C18P.A1J(context2, interfaceC22179Ah8);
                        return interfaceC22179Ah8.BEe(context2);
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public CharSequence BEd(InterfaceC21908AcS interfaceC21908AcS) {
                        return C18N.A0t(this.A00, 2132021956);
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                        C24750yX.A0G(interfaceC21908AcS, 0);
                        if (this.A04 || !C169917wk.A00.A01(this.A01, this.A02, interfaceC21908AcS)) {
                            return C169917wk.A00(interfaceC21908AcS);
                        }
                        return false;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public /* synthetic */ void C7B() {
                    }
                }, new InterfaceC22233AiB(context) { // from class: X.7wh
                    public final Context A00;
                    public final Integer A02 = C0RG.A05;
                    public final EnumC78663l7 A01 = EnumC78663l7.A0F;

                    {
                        this.A00 = context;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public boolean Adm() {
                        return true;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public Integer Av2() {
                        return this.A02;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public EnumC78663l7 Avx() {
                        return this.A01;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public /* synthetic */ int BEc(Context context2, InterfaceC22179Ah8 interfaceC22179Ah8, InterfaceC164647mX interfaceC164647mX) {
                        C18P.A1J(context2, interfaceC22179Ah8);
                        return interfaceC22179Ah8.BEe(context2);
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public CharSequence BEd(InterfaceC21908AcS interfaceC21908AcS) {
                        C131016Ek c131016EkA11 = AbstractC165627oS.A11(interfaceC21908AcS);
                        c131016EkA11.A00.B09(HighlightsTabMetadata.A04);
                        c131016EkA11.A01.A01.A00(C194949Hj.A01);
                        return "";
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                        C24750yX.A0G(interfaceC21908AcS, 0);
                        return false;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public /* synthetic */ void C7B() {
                    }
                }, new InterfaceC22233AiB(fbUserSession2, context) { // from class: X.7wi
                    public final Context A00;
                    public final FbUserSession A01;
                    public final Integer A03 = C0RG.A09;
                    public final EnumC78663l7 A02 = EnumC78663l7.A0Z;

                    {
                        this.A01 = fbUserSession2;
                        this.A00 = context;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public boolean Adm() {
                        return false;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public Integer Av2() {
                        return this.A03;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public EnumC78663l7 Avx() {
                        return this.A02;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public /* synthetic */ int BEc(Context context2, InterfaceC22179Ah8 interfaceC22179Ah8, InterfaceC164647mX interfaceC164647mX) {
                        C18P.A1J(context2, interfaceC22179Ah8);
                        return interfaceC22179Ah8.BEe(context2);
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public CharSequence BEd(InterfaceC21908AcS interfaceC21908AcS) {
                        Context context2;
                        int i;
                        String strA0f;
                        C131016Ek c131016EkA11 = AbstractC165627oS.A11(interfaceC21908AcS);
                        C6Eg c6Eg = (C6Eg) c131016EkA11.A01.A01.A00(C6Eg.A01);
                        String str3 = c6Eg != null ? c6Eg.A00 : null;
                        if (!((AbstractC187088rA) c131016EkA11.A00).A0F) {
                            context2 = this.A00;
                            i = 2132034520;
                        } else {
                            if (str3 != null && (strA0f = C18O.A0f(this.A00, str3, 2132034521)) != null) {
                                return strA0f;
                            }
                            context2 = this.A00;
                            i = 2132034522;
                        }
                        return C18N.A0t(context2, i);
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                        C24750yX.A0G(interfaceC21908AcS, 0);
                        NoteMetadata noteMetadata = (NoteMetadata) ((C131016Ek) interfaceC21908AcS).A00.B09(C5WQ.A00);
                        return noteMetadata != null && noteMetadata.A00.A0D() == EnumC170697y2.MENTION;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public /* synthetic */ void C7B() {
                    }
                }}), AbstractC061004r.A0C(new InterfaceC22233AiB[]{new C169847wd(false), new C169867wf(context, fbUserSession2, threadKey, (C149226xN) c0m4.get()), zA18 ? new C21381AKh(fbUserSession2, context) : null, new InterfaceC22233AiB(context) { // from class: X.7we
                    public final Context A00;
                    public final Integer A01 = C0RG.A0B;

                    {
                        this.A00 = context;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public boolean Adm() {
                        return true;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public Integer Av2() {
                        return this.A01;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public /* synthetic */ EnumC78663l7 Avx() {
                        return null;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public /* synthetic */ int BEc(Context context2, InterfaceC22179Ah8 interfaceC22179Ah8, InterfaceC164647mX interfaceC164647mX) {
                        C18P.A1J(context2, interfaceC22179Ah8);
                        return interfaceC22179Ah8.BEe(context2);
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public /* bridge */ /* synthetic */ CharSequence BEd(InterfaceC21908AcS interfaceC21908AcS) {
                        return C18N.A0t(this.A00, 2132030545);
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                        C24750yX.A0G(interfaceC21908AcS, 0);
                        return ((C131016Ek) interfaceC21908AcS).A00.B09(C1295868j.A00) != null;
                    }

                    @Override // p000X.InterfaceC22233AiB
                    public /* synthetic */ void C7B() {
                    }
                }}));
            case 27:
                C146466sc c146466sc = (C146466sc) this.A00;
                return ((C112095Na) AbstractC29061Hl.A06(c146466sc.A01, 68019)).A00(c146466sc.A02);
            case 28:
                C169927wl c169927wl = (C169927wl) this.A00;
                final Context context2 = c169927wl.A00;
                return new C169967wp(AbstractC061004r.A0C(new InterfaceC22220Ahx[]{new InterfaceC22220Ahx(context2) { // from class: X.7wm
                    public final Context A00;

                    {
                        this.A00 = context2;
                    }

                    @Override // p000X.InterfaceC22220Ahx
                    public C29X Azk(InterfaceC164647mX interfaceC164647mX, boolean z2) {
                        C29Y c29y = C29X.A02;
                        return AbstractC165637oT.A0S(C61682qx.A00(null, C0RG.A0A, 0, C18O.A05(EnumC45451zD.A07)), C0RG.A00, z2 ? C28u.FLEX_END : C28u.FLEX_START);
                    }

                    @Override // p000X.InterfaceC22220Ahx
                    public String Azl(InterfaceC21908AcS interfaceC21908AcS) {
                        String str3;
                        String strA00;
                        C9IP c9ip = (C9IP) AbstractC165627oS.A11(interfaceC21908AcS).A00.B09(C1296268n.A00);
                        return (c9ip == null || (str3 = c9ip.A00) == null || (strA00 = ((C208829w9) C272118f.A01(67603)).A00(this.A00, str3)) == null) ? "" : strA00;
                    }

                    @Override // p000X.InterfaceC22220Ahx
                    public C29V Azm() {
                        return C29V.A0B;
                    }

                    @Override // p000X.InterfaceC22220Ahx
                    public C29T Azn() {
                        return C29T.A04;
                    }

                    @Override // p000X.InterfaceC22220Ahx
                    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                        String str3;
                        C9IP c9ip;
                        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                        StickerPackMetadata stickerPackMetadata = (StickerPackMetadata) interfaceC164647mX.B09(C5WU.A00);
                        if (stickerPackMetadata != null && (str3 = stickerPackMetadata.A05) != null && (c9ip = (C9IP) interfaceC164647mX.B09(C1296268n.A00)) != null && c9ip.A00 != null && AbstractC188278uD.A00(str3)) {
                            if (C18N.A1X(C146606sq.A00((C146606sq) C272118f.A01(68452)), 36319566308457927L)) {
                                return true;
                            }
                        }
                        return false;
                    }
                }, new C169947wn(context2, c169927wl.A01, c169927wl.A03), new InterfaceC22220Ahx(context2) { // from class: X.7wo
                    public final Context A00;

                    {
                        this.A00 = context2;
                    }

                    @Override // p000X.InterfaceC22220Ahx
                    public C29X Azk(InterfaceC164647mX interfaceC164647mX, boolean z2) {
                        C29X c29xA0S;
                        long jA0F;
                        Integer num2;
                        C29Y c29y = C29X.A02;
                        if (z2) {
                            c29xA0S = AbstractC165637oT.A0S(null, C0RG.A00, C28u.FLEX_END);
                            jA0F = AbstractC165627oS.A0F();
                            num2 = C0RG.A0B;
                        } else {
                            c29xA0S = AbstractC165637oT.A0S(null, C0RG.A00, C28u.FLEX_START);
                            jA0F = AbstractC165627oS.A0F();
                            num2 = C0RG.A09;
                        }
                        return C61682qx.A00(c29xA0S, num2, 0, jA0F);
                    }

                    @Override // p000X.InterfaceC22220Ahx
                    public String Azl(InterfaceC21908AcS interfaceC21908AcS) {
                        Integer numA00;
                        C24750yX.A0G(interfaceC21908AcS, 0);
                        Context context3 = this.A00;
                        List listA00 = C118395hd.A00(((C131016Ek) interfaceC21908AcS).A00);
                        return (listA00 == null || (numA00 = C83V.A00((String) AbstractC12100Xa.A0V(listA00))) == null) ? "" : C18N.A0t(context3, numA00.intValue());
                    }

                    @Override // p000X.InterfaceC22220Ahx
                    public C29V Azm() {
                        return C29V.A0B;
                    }

                    @Override // p000X.InterfaceC22220Ahx
                    public C29T Azn() {
                        return C29T.A04;
                    }

                    @Override // p000X.InterfaceC22220Ahx
                    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                        Integer numA00;
                        Context context3 = this.A00;
                        List listA00 = C118395hd.A00(((C131016Ek) interfaceC21908AcS).A00);
                        String strA0t = "";
                        if (listA00 != null && (numA00 = C83V.A00((String) AbstractC12100Xa.A0V(listA00))) != null) {
                            strA0t = C18N.A0t(context3, numA00.intValue());
                        }
                        return !AbstractC18130li.A0Q(strA0t);
                    }
                }, c169927wl.A02.A18() ? new C21389AKp(context2) : null}));
            case 29:
                return Boolean.valueOf(!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342792751752337L));
            case 30:
                AbstractC272018e.A05(67686);
                return new C141316jM((FbUserSession) this.A00);
            case 31:
                return C18P.A0b(AbstractC165617oR.A0Q(((C170157x8) this.A00).A04), 72342633837568990L);
            case 32:
                return C18P.A0b(AbstractC165617oR.A0Q(((C170157x8) this.A00).A04), 72342633837634527L);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                AbstractC272018e.A05(16732);
                C5OB c5ob = (C5OB) this.A00;
                AnonymousClass289 anonymousClass289 = C5OB.A0H;
                return new C472325u(c5ob.A05, c5ob.A04);
            case 34:
                BusinessChatTitleBarSubtitleComponentImpl businessChatTitleBarSubtitleComponentImpl = (BusinessChatTitleBarSubtitleComponentImpl) this.A00;
                ThreadSummary threadSummary = businessChatTitleBarSubtitleComponentImpl.A01;
                long jLongValue = -1;
                long jLongValue2 = (threadSummary == null || (str = threadSummary.A1r) == null || (lA0g2 = AbstractC18180ln.A0g(str)) == null) ? -1L : lA0g2.longValue();
                String str3 = businessChatTitleBarSubtitleComponentImpl.A02.A17;
                if (str3 != null && (lA0g = AbstractC18180ln.A0g(str3)) != null) {
                    jLongValue = lA0g.longValue();
                }
                C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) C272118f.A01(16518)), C1OD.A02, "consumer_business_chat_animated_header_impression");
                if (c62112rgA00.isSampled()) {
                    c62112rgA00.A6X("consumer_id", Long.valueOf(jLongValue2));
                    c62112rgA00.A6X("page_id", Long.valueOf(jLongValue));
                    c62112rgA00.Beo();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                ((C2JG) this.A00).A03(true);
                return new C2JO(new C8sD(15));
            case 36:
                return new C8XM(((C177748Wt) this.A00).A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                Set setKeySet = ((C177748Wt) this.A00).A01.keySet();
                C24750yX.A0C(setKeySet);
                return setKeySet;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                final C2JG c2jg = (C2JG) this.A00;
                return new Runnable() { // from class: X.95I
                    public static final String __redex_internal_original_name = "CommunityChatTitleBarSubtitleAnimationComponent$render$runnable$1$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        c2jg.A05(C21782AaJ.A00);
                    }
                };
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C124495tZ c124495tZ = (C124495tZ) this.A00;
                final C52742Wq c52742Wq = (C52742Wq) c124495tZ.A04.A00.get();
                c124495tZ.A05.A00.get();
                C24750yX.A0G(c124495tZ.A00, 0);
                boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320283567734958L);
                final InterfaceExecutorC879147r interfaceExecutorC879147rARm = c52742Wq.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImpl = new MailboxFutureImpl(interfaceExecutorC879147rARm);
                if (!interfaceExecutorC879147rARm.CtE(new C22493AmX(2, c52742Wq, mailboxFutureImpl, new AbstractC89134Dp(interfaceExecutorC879147rARm) { // from class: X.5td
                    @Override // p000X.AbstractC89134Dp
                    public C4AO A00() {
                        C52742Wq c52742Wq2 = c52742Wq;
                        L7B l7b = C52742Wq.A00;
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c52742Wq2.mMailboxApiHandleMetaProvider.ARm(0);
                        MailboxFutureImpl mailboxFutureImpl2 = new MailboxFutureImpl(interfaceExecutorC879147rARm2);
                        if (!interfaceExecutorC879147rARm2.CtE(new C22442Alh(1, c52742Wq2, this, mailboxFutureImpl2))) {
                            mailboxFutureImpl2.cancel(false);
                        }
                        return mailboxFutureImpl2;
                    }
                }, zAc4))) {
                    mailboxFutureImpl.cancel(false);
                }
                return mailboxFutureImpl;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                ((StickerSuggestionsController) this.A00).A0I.A00.get();
                return new C141196j4(((MobileConfigUnsafeContext) C1CO.A08()).AxI(36601810081814471L), (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36601814377306058L), ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320335105048818L));
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return ((C136996bR) this.A00).A03.A00(67875);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                AbstractC272018e.A05(67383);
                C137226br c137226br = (C137226br) this.A00;
                C137236bs c137236bs2 = c137226br.composerContext;
                if (c137236bs2 == null) {
                    str2 = "composerContext";
                } else {
                    AbstractC90674Kz abstractC90674Kz = c137226br.composerSurface;
                    if (abstractC90674Kz == null) {
                        str2 = "composerSurface";
                    } else {
                        FbUserSession fbUserSession3 = c137226br.fbUserSession;
                        if (fbUserSession3 == null) {
                            str2 = "fbUserSession";
                        } else {
                            EBB ebb = c137226br.composerHooks;
                            if (ebb == null) {
                                str2 = "composerHooks";
                            } else {
                                InterfaceC161447h8 interfaceC161447h8 = c137226br.hasComposerState;
                                if (interfaceC161447h8 == null) {
                                    str2 = "hasComposerState";
                                } else {
                                    InterfaceC161457h9 interfaceC161457h9 = c137226br.hasCurrentThread;
                                    if (interfaceC161457h9 != null) {
                                        return D0H.A00(fbUserSession3, abstractC90674Kz, interfaceC161447h8, interfaceC161457h9, ebb, c137236bs2);
                                    }
                                    str2 = "hasCurrentThread";
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c1282762f = new C1282762f();
                interfaceC22548AnS = ((C168937v6) this.A00).A0Q.A03;
                num = C0RG.A0h;
                c1282762f.A01(interfaceC22548AnS.CsH(num));
                return c1282762f.A00();
            case 44:
                c1282762f = new C1282762f();
                interfaceC22548AnS = ((C168937v6) this.A00).A0Q.A03;
                num = C0RG.A0l;
                c1282762f.A01(interfaceC22548AnS.CsH(num));
                return c1282762f.A00();
            case 45:
                if (((C168937v6) this.A00).A0W) {
                    return new A7Z();
                }
                return null;
            case 46:
                c1282762f = new C1282762f();
                interfaceC22548AnS = ((C168937v6) this.A00).A0Q.A03;
                num = C0RG.A0b;
                c1282762f.A01(interfaceC22548AnS.CsH(num));
                return c1282762f.A00();
            case 47:
                c1282762f = new C1282762f();
                interfaceC22548AnS = ((C168937v6) this.A00).A0Q.A03;
                num = C0RG.A0c;
                c1282762f.A01(interfaceC22548AnS.CsH(num));
                return c1282762f.A00();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            case 49:
                return ((C51p) AbstractC272018e.A05(49243)).A01((Fragment) this.A00);
        }
    }
}
