package p000X;

import android.net.Uri;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import kotlin.jvm.functions.Function0;

/* renamed from: X.6Rq */
/* loaded from: classes4.dex */
public final class C134166Rq {
    public final C273418w A00 = C273518x.A00(284);
    public final C0K4 A01 = AnonymousClass016.A01(C134176Rr.A00);

    public static final C186418px A00(C134166Rq c134166Rq, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06) {
        String str;
        String str2 = (String) function0.invoke();
        if (str2 == null || (str = (String) function02.invoke()) == null) {
            return null;
        }
        return new C186418px(A01(c134166Rq, (Integer) function03.invoke(), (Long) function04.invoke(), str, (String) function05.invoke(), (String) function06.invoke()), str2);
    }

    public static final C130906Du A01(C134166Rq c134166Rq, Integer num, Long l, String str, String str2, String str3) {
        return new C130906Du((str2 == null || str2.length() == 0) ? null : C0C4.A01((C83953vD) c134166Rq.A01.getValue(), str2), (str3 == null || str3.length() == 0) ? null : C0C4.A01((C83953vD) c134166Rq.A01.getValue(), str3), null, num, l, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Uri A02(C6DJ c6dj) {
        ECS ecs = (ECS) c6dj;
        String strA04 = ((C0C9) this.A00.A00.get()).A04(ecs.mResultSet.getNullableLong(0, MapboxConstants.ANIMATION_DURATION_SHORT), ecs.mResultSet.getString(0, 148), ecs.mResultSet.getString(0, 149), false);
        if (strA04 == null || AbstractC18130li.A0Q(strA04)) {
            return null;
        }
        return AbstractC93754aD.A0H(strA04, this.A01);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Uri A03(C6DJ c6dj, int i) {
        ECS ecs = (ECS) c6dj;
        String string = ecs.mResultSet.getString(i, 36);
        if (string == null) {
            string = ((C0C9) C273418w.A0D(this.A00)).A04(ecs.mResultSet.getNullableLong(i, 20), ecs.mResultSet.getString(i, 18), ecs.mResultSet.getString(i, 19), false);
            if (string == null) {
                return null;
            }
        }
        if (AbstractC18130li.A0Q(string)) {
            return null;
        }
        return AbstractC93754aD.A0H(string, this.A01);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Uri A04(C6DJ c6dj, int i) {
        ECS ecs = (ECS) c6dj;
        String strA04 = ((C0C9) this.A00.A00.get()).A04(ecs.mResultSet.getNullableLong(i, 28), ecs.mResultSet.getString(i, 26), ecs.mResultSet.getString(i, 27), false);
        if (strA04 == null || AbstractC18130li.A0Q(strA04)) {
            return null;
        }
        return C0C4.A01((C83953vD) this.A01.getValue(), strA04);
    }

    public final Uri A05(InterfaceC165077nI interfaceC165077nI, int i) {
        String strA04 = ((C0C9) C273418w.A0D(this.A00)).A04(interfaceC165077nI.B9y(i), interfaceC165077nI.BA1(i), interfaceC165077nI.BA2(i), false);
        if (strA04 == null || AbstractC18130li.A0Q(strA04)) {
            return null;
        }
        return AbstractC93754aD.A0H(strA04, this.A01);
    }
}
