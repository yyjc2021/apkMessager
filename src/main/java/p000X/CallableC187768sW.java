package p000X;

import android.hardware.Camera;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* renamed from: X.8sW */
/* loaded from: classes5.dex */
public final class CallableC187768sW implements Callable {

    /* renamed from: $t */
    public final int f529$t;
    public final Object A00;

    @NeverInline
    public CallableC187768sW(Object obj, int i) {
        this.f529$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:268:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:342:0x016c A[SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() {
        ThreadSummary threadSummary;
        ThreadKey threadKey;
        boolean zA0q;
        boolean zEquals;
        boolean z;
        IYH iyh;
        boolean zStartsWith;
        C54057QnH c54057QnH;
        switch (this.f529$t) {
            case 0:
                C175088Ff c175088Ff = (C175088Ff) this.A00;
                if (!c175088Ff.A07()) {
                    throw new C21678AWa(c175088Ff, "Failed to lock automatics (focus, exposure, white-balance)");
                }
                c54057QnH = c175088Ff.A07;
                synchronized (c54057QnH) {
                    if (c54057QnH.A06 != null) {
                        c54057QnH.A06.autoFocus(null);
                    }
                    Camera.Parameters parameters = c54057QnH.A00;
                    if (parameters.isAutoExposureLockSupported()) {
                        parameters.setAutoExposureLock(true);
                    }
                    if (parameters.isAutoWhiteBalanceLockSupported()) {
                        parameters.setAutoWhiteBalanceLock(true);
                    }
                    C54057QnH.A03(c54057QnH);
                    c54057QnH.A03 = true;
                    break;
                }
            case 1:
                C175088Ff c175088Ff2 = (C175088Ff) this.A00;
                if (!c175088Ff2.A07()) {
                    throw new C21678AWa(c175088Ff2, "Failed to unlock automatics (focus, exposure, white-balance)");
                }
                c54057QnH = c175088Ff2.A07;
                synchronized (c54057QnH) {
                    c54057QnH.A07();
                    Camera.Parameters parameters2 = c54057QnH.A00;
                    if (parameters2.isAutoExposureLockSupported()) {
                        parameters2.setAutoExposureLock(false);
                    }
                    if (parameters2.isAutoWhiteBalanceLockSupported()) {
                        parameters2.setAutoWhiteBalanceLock(false);
                    }
                    C54057QnH.A03(c54057QnH);
                    c54057QnH.A03 = false;
                    break;
                }
            case 2:
                C175088Ff c175088Ff3 = (C175088Ff) this.A00;
                if (c175088Ff3.A0J != null) {
                    C175088Ff.A01(c175088Ff3);
                }
                c175088Ff3.A04 = null;
                c175088Ff3.A0G.clear();
                return null;
            case 3:
                C137606cY c137606cY = (C137606cY) this.A00;
                String strA0E = c137606cY.A0E(c137606cY.A0P);
                if (strA0E == null) {
                    return null;
                }
                C1D3 c1d3 = c137606cY.A0W;
                c137606cY.A0Q = strA0E.toLowerCase(c1d3.A04());
                synchronized (c137606cY) {
                    threadSummary = c137606cY.A0H;
                }
                if (threadSummary != null && ((zA0q = ThreadKey.A0q((threadKey = threadSummary.A0i))) || threadKey.A1L() || threadKey.A1P() || ThreadKey.A0a(threadKey) || ThreadKey.A0b(threadKey))) {
                    Locale localeA04 = c1d3.A04();
                    C137726ck c137726ck = c137606cY.A0D;
                    String str = c137606cY.A0Q;
                    Preconditions.checkNotNull(str);
                    ImmutableList.Builder builderA02 = C137606cY.A02(c137606cY, c137726ck, str, localeA04);
                    C137726ck c137726ck2 = c137606cY.A0E;
                    String str2 = c137606cY.A0Q;
                    Preconditions.checkNotNull(str2);
                    ImmutableList.Builder builderA022 = C137606cY.A02(c137606cY, c137726ck2, str2, localeA04);
                    String strA18 = c137606cY.A0Q;
                    Preconditions.checkNotNull(strA18);
                    ImmutableList.Builder builder = ImmutableList.builder();
                    if (!zA0q) {
                        C2NJ c2nj = (C2NJ) C1C7.A04(c137606cY.A04, 16774);
                        if (C137606cY.A00(c137606cY, strA18) >= 3 || strA18.startsWith(Character.toString('@'))) {
                            C24750yX.A0G(strA18, 0);
                            if (C24750yX.A0W("@", 1, strA18)) {
                                strA18 = AbstractC93734aB.A18(strA18, 1);
                            }
                            C4GG it = C1072752b.A01((C1072752b) C1C7.A04(c137606cY.A04, 49244), c137606cY.A0H, true).iterator();
                            while (it.hasNext()) {
                                User userA0Z = C18N.A0Z(it);
                                String strA0E2 = c2nj.A0E(threadSummary, userA0Z.A0n.f3830id);
                                if (userA0Z.A0C()) {
                                    strA0E2 = userA0Z.A1S;
                                }
                                if (userA0Z.A02() != C2MA.NOT_BLOCKED) {
                                    z = ((GLG) c137606cY.A0b.get()).A01();
                                }
                                if (AbstractC157967ay.A01(userA0Z, strA18, localeA04, z)) {
                                    iyh = new IYH(userA0Z, strA0E2, true);
                                } else if (z) {
                                    zStartsWith = strA0E2 != null ? AbstractC93734aB.A1B(localeA04, strA0E2).equals(strA18) : false;
                                    if (!zStartsWith) {
                                        iyh = new IYH(userA0Z, strA0E2, false);
                                    }
                                } else {
                                    if (strA0E2 != null) {
                                        zStartsWith = AbstractC93734aB.A1B(localeA04, strA0E2).startsWith(strA18);
                                    }
                                    if (!zStartsWith) {
                                    }
                                }
                                builder.add((Object) iyh);
                            }
                        }
                    }
                    synchronized (c137606cY) {
                        zEquals = threadKey.equals(c137606cY.A0G);
                    }
                    String strA182 = c137606cY.A0Q;
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    if (c137606cY.A0G != null) {
                        int selectionStart = c137606cY.A06.A02.getSelectionStart() - strA182.length();
                        EnumC39796Iv3 enumC39796Iv3A00 = AbstractC157967ay.A00(strA182);
                        C24750yX.A0G(enumC39796Iv3A00, 1);
                        EnumC39796Iv3 enumC39796Iv3 = EnumC39796Iv3.A03;
                        if (enumC39796Iv3A00 != enumC39796Iv3) {
                            strA182 = AbstractC93734aB.A18(strA182, 1);
                        }
                        List<AbstractC40273J7s> listA05 = C137606cY.A05(c137606cY, c137606cY.A0G);
                        if (listA05 != null) {
                            for (AbstractC40273J7s abstractC40273J7s : listA05) {
                                FbUserSession fbUserSession = c137606cY.A04;
                                IFF iff = new IFF(enumC39796Iv3A00, strA182, localeA04, selectionStart);
                                String strA01 = abstractC40273J7s.A01();
                                if (JDY.A00(fbUserSession, iff, ImmutableList.m412of((Object) EnumC39796Iv3.A05, (Object) enumC39796Iv3), strA01 != null ? ImmutableList.m411of((Object) strA01) : ImmutableList.m410of(), false, true)) {
                                    builder2.add((Object) abstractC40273J7s);
                                }
                            }
                        }
                    }
                    builderA02.addAll(builder.build());
                    builderA02.addAll(builderA022.build());
                    builderA02.addAll(builder2.build());
                    builderA02.build();
                    if (zEquals) {
                        return builderA02.build();
                    }
                }
                return null;
            case 4:
                return ((C125145uo) ((C8Pz) this.A00).A0A.A00.get()).A00().AmM().get();
            case 5:
                C64352vo c64352vo = new C64352vo(85);
                c64352vo.A09("max_names_count", 3);
                C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
                c84793wtA00.A04 = 0L;
                c84793wtA00.A0F(false);
                return c84793wtA00;
            case 6:
                return AbstractC29061Hl.A06((AnonymousClass473) this.A00, 66420);
            case 7:
                try {
                    return ((C8p4) this.A00).A09.A00().AmM().get();
                } catch (InterruptedException unused) {
                    throw AnonymousClass001.A0T("This is not expected to fail, if it does, something wrong with engine initialization");
                } catch (ExecutionException unused2) {
                    throw AnonymousClass001.A0T("This is not expected to fail, if it does, something wrong with engine initialization");
                }
            default:
                C125165uq c125165uq = (C125165uq) this.A00;
                Integer num = c125165uq.A0E;
                Integer num2 = C0RG.A00;
                if (num == num2) {
                    return null;
                }
                try {
                    C8RR c8rr = (C8RR) c125165uq.A01.get();
                    if (c8rr != null) {
                        c8rr.A0C();
                    }
                } catch (InterruptedException | ExecutionException e) {
                    C18960nH.A0H("WebrtcManagerAsync", "Failed to get engine instance on logout", e);
                }
                c125165uq.A01 = C18N.A0f();
                c125165uq.A02 = C18N.A0f();
                c125165uq.A0E = num2;
                return null;
        }
        return null;
    }
}
