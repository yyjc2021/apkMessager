package com.facebook.p116ui.browser.clickidconfig;

import android.text.TextUtils;
import com.facebook.browser.lite.util.clickid.ClickIDAppender;
import com.facebook.inject.FbInjector;
import com.google.common.base.Function;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import p000X.C0M4;
import p000X.C105664xo;
import p000X.C105674xp;
import p000X.C105794y5;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C271918d;
import p000X.C47080Mby;

/* loaded from: classes4.dex */
public final class ClickIDHelper {
    public static final long A04 = TimeUnit.MILLISECONDS.convert(1, TimeUnit.HOURS);
    public final C0M4 A00;
    public final C105674xp A01;
    public final C105664xo A02;
    public volatile ClickIDAppender A03;

    public ClickIDHelper() {
        this.A00 = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 99465);
        this.A02 = new C105664xo(A04);
        this.A03 = null;
        this.A01 = new C105674xp(this);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 com.facebook.ui.browser.clickidconfig.ClickIDHelper) */
    public static synchronized ClickIDAppender A00(ClickIDHelper clickIDHelper) {
        ClickIDAppender clickIDAppender;
        synchronized (clickIDHelper) {
            if (clickIDHelper.A03 == null) {
                AtomicReference atomicReference = clickIDHelper.A01.A02;
                C105794y5 c105794y5 = (C105794y5) atomicReference.get();
                String[] strArr = c105794y5 == null ? null : c105794y5.A02;
                C105794y5 c105794y52 = (C105794y5) atomicReference.get();
                String[] strArr2 = c105794y52 == null ? null : c105794y52.A04;
                if (strArr != null || strArr2 != null) {
                    C47080Mby c47080Mby = ClickIDAppender.Companion;
                    List listAsList = Arrays.asList(strArr);
                    List listAsList2 = Arrays.asList(strArr2);
                    C18P.A1I(listAsList, listAsList2);
                    clickIDHelper.A03 = new ClickIDAppender(ClickIDAppender.initHybrid0(listAsList, listAsList2));
                }
            }
            clickIDAppender = clickIDHelper.A03;
        }
        return clickIDAppender;
    }

    public String A01(Function function, String str, String str2) {
        C105794y5 c105794y5;
        String[] strArr;
        int length;
        ClickIDAppender clickIDAppenderA00 = A00(this);
        if (clickIDAppenderA00 != null) {
            String fbclid = clickIDAppenderA00.getFbclid(str);
            if (TextUtils.isEmpty(fbclid)) {
                if (C18N.A1X(C1CO.A08(), 36323169783271412L)) {
                    str2 = clickIDAppenderA00.toNewFbcFourCC(str2);
                }
                fbclid = (String) function.apply(clickIDAppenderA00.extractDestDomain(str));
            }
            if (TextUtils.isEmpty(fbclid) && (c105794y5 = (C105794y5) this.A01.A02.get()) != null && (length = (strArr = c105794y5.A01).length) > 0) {
                fbclid = strArr[new Random().nextInt(length)];
            }
            if (!TextUtils.isEmpty(fbclid)) {
                if (C18N.A1X(C1CO.A08(), 36323169782550506L)) {
                    if (C18N.A1X(C1CO.A08(), 36323169783271412L)) {
                        if (str2 == null || str2.isEmpty()) {
                            str2 = "CLCK";
                        }
                        fbclid = clickIDAppenderA00.setClickTimestampWithSource(fbclid, System.currentTimeMillis(), str2);
                    } else {
                        fbclid = clickIDAppenderA00.setClickTimestamp(fbclid, System.currentTimeMillis());
                    }
                }
                return clickIDAppenderA00.appendFbclid(str, fbclid);
            }
        }
        return str;
    }
}
