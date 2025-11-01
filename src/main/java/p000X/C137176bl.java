package p000X;

import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.6bl */
/* loaded from: classes4.dex */
public final class C137176bl {
    public C137206bo A00;
    public boolean A01;
    public String A02;

    /* JADX WARN: Removed duplicated region for block: B:211:0x00cd A[EDGE_INSN: B:211:0x00cd->B:166:0x00cd BREAK  A[LOOP:0: B:134:0x004a->B:158:0x00bd], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x00bd A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(C137176bl c137176bl) {
        String str;
        C1YE c1ye;
        Throwable th;
        long j;
        boolean zA0F;
        boolean zA03;
        long j2;
        if (!c137176bl.A01) {
            return null;
        }
        C137206bo c137206bo = c137176bl.A00;
        if (c137206bo != null) {
            C137196bn c137196bn = c137206bo.A00.A00;
            String[] strArr = c137196bn.A03;
            if (strArr == null) {
                int i = c137196bn.A00;
                if (i == -1) {
                    i = C137196bn.A00(c137196bn) ? 1 : 0;
                    if (C137196bn.A01(c137196bn)) {
                        i++;
                    }
                    c137196bn.A00 = i;
                }
                strArr = new String[i];
                char c = 0;
                if (C137196bn.A00(c137196bn)) {
                    strArr[0] = "avatar_hot_like";
                    c = 1;
                }
                if (C137196bn.A01(c137196bn)) {
                    strArr[c] = "base_hot_like";
                }
                c137196bn.A03 = strArr;
            }
            int length = strArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    str = null;
                    break;
                }
                str = strArr[i2];
                C137206bo c137206bo2 = c137176bl.A00;
                if (c137206bo2 == null) {
                    break;
                }
                C137196bn c137196bn2 = c137206bo2.A00.A00;
                AtomicInteger atomicInteger = C1Y5.A04;
                atomicInteger.getAndIncrement();
                c1ye = c137196bn2.A06;
                c1ye.A05("messaging.composer.hotlike.HotLikeExtensionInterfaceSpec", "shouldOverride");
                try {
                    if (str.equals("avatar_hot_like") && C137196bn.A00(c137196bn2)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.avatar.hotlike.impl.HotLikeAvatarExtensionImplementation", "shouldOverride");
                        try {
                            try {
                                zA03 = c137196bn2.A01.A03();
                                j2 = c1ye.A00;
                                if (Systrace.A0F(j2)) {
                                    C0CT.A00(j2, 820237276);
                                }
                                if (!zA03) {
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            C0CT.A00(j, 820237276);
                            throw th;
                        }
                    } else if (str.equals("base_hot_like") && C137196bn.A01(c137196bn2)) {
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.composer.hotlike.base.impl.HotLikeBaseExtensionImplementation", "shouldOverride");
                        zA03 = true;
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                        if (!zA03) {
                            break;
                        }
                        i2++;
                    } else {
                        i2++;
                    }
                } finally {
                    c1ye.A00();
                }
            }
            if (!C24750yX.areEqual(str, c137176bl.A02)) {
                if (str != null) {
                    C137206bo c137206bo3 = c137176bl.A00;
                    if (c137206bo3 != null) {
                        C137196bn c137196bn3 = c137206bo3.A00.A00;
                        AtomicInteger atomicInteger2 = C1Y5.A04;
                        atomicInteger2.getAndIncrement();
                        c1ye = c137196bn3.A06;
                        c1ye.A05("messaging.composer.hotlike.HotLikeExtensionInterfaceSpec", "onPluginChange");
                        try {
                            try {
                                if (str.equals("avatar_hot_like") && C137196bn.A00(c137196bn3)) {
                                    atomicInteger2.getAndIncrement();
                                    c1ye.A04("messaging.avatar.hotlike.impl.HotLikeAvatarExtensionImplementation", "onPluginChange");
                                    c137196bn3.A01.A00 = null;
                                } else if (str.equals("base_hot_like") && C137196bn.A01(c137196bn3)) {
                                    atomicInteger2.getAndIncrement();
                                    c1ye.A04("messaging.composer.hotlike.base.impl.HotLikeBaseExtensionImplementation", "onPluginChange");
                                    c137196bn3.A02.A00 = true;
                                }
                                long j3 = c1ye.A00;
                                if (Systrace.A0F(j3)) {
                                    C0CT.A00(j3, 820237276);
                                }
                            } catch (Exception e2) {
                                throw e2;
                            }
                        } finally {
                            th = th;
                            if (!zA0F) {
                            }
                            C0CT.A00(j, 820237276);
                            throw th;
                        }
                    }
                }
                c137176bl.A02 = str;
            }
            return str;
        }
        C24750yX.A0O("extension");
        throw C0RU.createAndThrow();
    }
}
