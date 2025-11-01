package com.facebook.common.dextricks.classtracing.logger;

import com.facebook.common.dextricks.classid.ClassId;
import com.facebook.common.dextricks.classtracing.logger.ClassTracingLoggerLite;
import com.facebook.systrace.Systrace;
import java.io.IOException;
import java.util.concurrent.ConcurrentLinkedQueue;
import p000X.AbstractC23620vY;
import p000X.InterfaceC16480iN;

/* loaded from: classes.dex */
public class ClassTracingLoggerLite {
    public static final ConcurrentLinkedQueue A00 = new ConcurrentLinkedQueue();
    public static volatile boolean A01;
    public static volatile boolean A02;

    static {
        InterfaceC16480iN interfaceC16480iN = new InterfaceC16480iN() { // from class: X.0iR
            @Override // p000X.InterfaceC16480iN
            public void Car() {
                if (Systrace.A0F(34359738368L)) {
                    Systrace.A03(34359738368L, "CLASS_LOAD_TRACE", 0);
                    ClassTracingLoggerLite.A02 = true;
                    ClassTracingLoggerLite.A01 = AnonymousClass001.A1N(ClassTracingLoggerLite.A02 ? 1 : 0);
                }
            }

            @Override // p000X.InterfaceC16480iN
            public void Cas() throws IOException {
                if (Systrace.A0F(34359738368L)) {
                    ClassTracingLoggerLite.A02 = false;
                    ClassTracingLoggerLite.A01 = AnonymousClass001.A1N(ClassTracingLoggerLite.A02 ? 1 : 0);
                    Systrace.A05(34359738368L, "CLASS_LOAD_TRACE", 0);
                }
            }
        };
        String[][] strArr = Systrace.A03;
        AbstractC23620vY.A01(interfaceC16480iN);
    }

    public static void beginClassLoad(String str) {
        if (A01) {
            boolean z = ClassId.sInitialized;
        }
    }

    public static void classLoaded(Class cls) {
        if (A01 && ClassId.sInitialized) {
            A00.add(Long.valueOf(ClassId.getClassId(cls)));
        }
    }

    public static void classNotFound() {
        if (A01 && ClassId.sInitialized) {
            A00.add(-1L);
        }
    }
}
