package p000X;

import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReadWriteLock;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qaj */
/* loaded from: classes10.dex */
public final class C53770Qaj {
    public static final Object A08 = AnonymousClass001.A0S();
    public static volatile C53770Qaj A09;
    public int A00;
    public C52762Psx A01;
    public InterfaceC55506RjX A02;
    public InterfaceC55594RlG A03;
    public InterfaceC55507RjY A04;
    public Set A05;
    public ReadWriteLock A06;
    public volatile int A07;

    public static C53770Qaj A00() {
        C53770Qaj c53770Qaj;
        synchronized (A08) {
            c53770Qaj = A09;
            C06D.A06(AnonymousClass001.A1S(c53770Qaj), "EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.");
        }
        return c53770Qaj;
    }

    public int A01() {
        ReadWriteLock readWriteLock = this.A06;
        readWriteLock.readLock().lock();
        try {
            return this.A07;
        } finally {
            AnonymousClass001.A1K(readWriteLock);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x008c A[Catch: all -> 0x00f0, TryCatch #0 {all -> 0x00f0, blocks: (B:88:0x0065, B:90:0x0069, B:92:0x006d, B:94:0x007c, B:98:0x009d, B:100:0x00a7, B:104:0x00ad, B:106:0x00b9, B:107:0x00bc, B:109:0x00c9, B:111:0x00cf, B:113:0x00dd, B:115:0x00e5, B:95:0x008c), top: B:128:0x0065 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CharSequence A02(CharSequence charSequence, int i, int i2, int i3) {
        C54146Qx8 c54146Qx8;
        AbstractC51369Orp[] abstractC51369OrpArr;
        int iMax = i2;
        int iMin = i;
        CharSequence charSequence2 = charSequence;
        C06D.A06(AbstractC93754aD.A1R(A01()), "Not initialized yet");
        if (i < 0) {
            throw AnonymousClass001.A0L("start cannot be negative");
        }
        if (i2 < 0) {
            throw AnonymousClass001.A0L("end cannot be negative");
        }
        C06D.A05(AbstractC36437HSs.A1Z(iMin, iMax), "start should be <= than end");
        if (charSequence == null) {
            return null;
        }
        C06D.A05(AbstractC36437HSs.A1Z(iMin, charSequence2.length()), "start should be < than charSequence length");
        C06D.A05(AbstractC36437HSs.A1Z(iMax, charSequence2.length()), "end should be < than charSequence length");
        if (charSequence2.length() == 0 || iMin == iMax) {
            return charSequence2;
        }
        boolean z = i3 == 1;
        C53972Qk9 c53972Qk9 = this.A01.A01;
        boolean z2 = charSequence2 instanceof HU9;
        if (z2) {
            HU9.A02((HU9) charSequence2);
        }
        if (!z2) {
            try {
                if (charSequence2 instanceof Spannable) {
                    c54146Qx8 = new C54146Qx8();
                    c54146Qx8.A01 = false;
                    c54146Qx8.A00 = (Spannable) charSequence2;
                } else if (!(charSequence2 instanceof Spanned) || ((Spanned) charSequence2).nextSpanTransition(i - 1, i2 + 1, AbstractC51369Orp.class) > iMax) {
                    c54146Qx8 = null;
                } else {
                    c54146Qx8 = new C54146Qx8();
                    c54146Qx8.A01 = false;
                    c54146Qx8.A00 = new SpannableString(charSequence2);
                }
            } finally {
            }
        }
        if (c54146Qx8 != null && (abstractC51369OrpArr = (AbstractC51369Orp[]) c54146Qx8.getSpans(iMin, iMax, AbstractC51369Orp.class)) != null && (abstractC51369OrpArr.length) > 0) {
            for (AbstractC51369Orp abstractC51369Orp : abstractC51369OrpArr) {
                int spanStart = c54146Qx8.getSpanStart(abstractC51369Orp);
                int spanEnd = c54146Qx8.getSpanEnd(abstractC51369Orp);
                if (spanStart != iMax) {
                    c54146Qx8.removeSpan(abstractC51369Orp);
                }
                iMin = Math.min(spanStart, iMin);
                iMax = Math.max(spanEnd, iMax);
            }
        }
        if (iMin != iMax && iMin < charSequence2.length()) {
            InterfaceC55507RjY interfaceC55507RjY = c53972Qk9.A01;
            C54187Qxt c54187Qxt = new C54187Qxt();
            c54187Qxt.A01 = c54146Qx8;
            c54187Qxt.A00 = interfaceC55507RjY;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C54146Qx8 c54146Qx82 = (C54146Qx8) C53972Qk9.A00(c54187Qxt, c53972Qk9, charSequence2, iMin, iMax, Integer.MAX_VALUE, z);
            if (c54146Qx82 != null) {
                charSequence2 = c54146Qx82.A00;
            }
        }
        if (!z2) {
            return charSequence2;
        }
        ((HU9) charSequence2).A03();
        return charSequence2;
    }

    public void A03(AbstractC52803Pte abstractC52803Pte) {
        Executor executor;
        Runnable rpl;
        Handler handlerCreateAsync = Handler.createAsync(Looper.getMainLooper());
        handlerCreateAsync.getClass();
        ExecutorC28915Diq executorC28915Diq = new ExecutorC28915Diq(handlerCreateAsync, 0);
        C52421Pn2 c52421Pn2 = new C52421Pn2();
        c52421Pn2.A00 = abstractC52803Pte;
        c52421Pn2.A01 = executorC28915Diq;
        ReadWriteLock readWriteLock = this.A06;
        readWriteLock.writeLock().lock();
        try {
            if (this.A07 == 1) {
                executor = c52421Pn2.A01;
                rpl = new RLB(c52421Pn2);
            } else if (this.A07 != 2) {
                this.A05.add(c52421Pn2);
            } else {
                IllegalStateException illegalStateExceptionA0P = AnonymousClass001.A0P("Initialization failed prior to registering this callback, please add an initialization callback to the EmojiCompat.Config instead to see the cause.");
                executor = c52421Pn2.A01;
                rpl = new RPL(c52421Pn2, illegalStateExceptionA0P);
            }
            executor.execute(rpl);
        } finally {
            AbstractC50865Og0.A1X(readWriteLock);
        }
    }

    public void A04(Throwable th) {
        Set set = this.A05;
        ArrayList arrayListA0u = AnonymousClass001.A0u(set.size());
        ReadWriteLock readWriteLock = this.A06;
        readWriteLock.writeLock().lock();
        try {
            this.A07 = 2;
            arrayListA0u.addAll(set);
            set.clear();
            AbstractC50865Og0.A1X(readWriteLock);
            for (int i = 0; i < arrayListA0u.size(); i++) {
                C52421Pn2 c52421Pn2 = (C52421Pn2) arrayListA0u.get(i);
                c52421Pn2.A01.execute(new RPL(c52421Pn2, th));
            }
        } catch (Throwable th2) {
            AbstractC50865Og0.A1X(readWriteLock);
            throw th2;
        }
    }
}
