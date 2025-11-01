package com.facebook.java2js;

import java.lang.reflect.InvocationTargetException;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0CT;
import p000X.InterfaceC44100Kr6;
import p000X.InterfaceC44255Ktc;
import p000X.J1U;
import p000X.K9X;

/* loaded from: classes8.dex */
public class JSToJavaTrampolines {
    public static long callInvokable(JSExecutionScope jSExecutionScope, long j, long[] jArr) {
        int i = 0;
        AnonymousClass066.A04(AnonymousClass001.A1S(jSExecutionScope));
        C0CT.A01(536870912L, "callAsFunction", 898397435);
        J1U.A00++;
        try {
            InterfaceC44255Ktc interfaceC44255Ktc = (InterfaceC44255Ktc) LocalJSRef.asJavaObject(jSExecutionScope, j, InterfaceC44255Ktc.class);
            int length = jArr.length;
            LocalJSRef[] localJSRefArr = new LocalJSRef[length];
            int i2 = 0;
            while (i < length) {
                localJSRefArr[i2] = new LocalJSRef(jArr[i]);
                i++;
                i2++;
            }
            long j2 = interfaceC44255Ktc.BUc(jSExecutionScope, localJSRefArr).mEncoded;
            C0CT.A00(536870912L, -224812481);
            return j2;
        } catch (Throwable th) {
            C0CT.A00(536870912L, -1543164426);
            throw th;
        }
    }

    public static long getJSReadableProperty(JSExecutionScope jSExecutionScope, long j, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AnonymousClass066.A04(AnonymousClass001.A1S(jSExecutionScope));
        int i = (((int) ((j & LocalJSRef.JAVA_OBJECT_ARENA_ID_MASK) >> 16)) << 8) >> 8;
        LocalJSRef.asJavaObject(jSExecutionScope, j, InterfaceC44100Kr6.class);
        if (jSExecutionScope.memoryArena.mArenaId != i) {
            jSExecutionScope = jSExecutionScope.jsContext.mGlobalScope;
            AnonymousClass066.A04(AnonymousClass001.A1P(jSExecutionScope.memoryArena.mArenaId, i));
        }
        jSExecutionScope.enter();
        try {
            if (!"toJSON".equals(str)) {
                throw AnonymousClass001.A0R("getPropertyValue");
            }
            long j2 = LocalJSRef.wrapJavaObject(jSExecutionScope, new K9X()).mEncoded;
            jSExecutionScope.close();
            return j2;
        } catch (Throwable th) {
            try {
                jSExecutionScope.close();
                throw th;
            } catch (Throwable th2) {
                Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                throw th;
            }
        }
    }

    public static String[] getJSReadablePropertyNames(JSExecutionScope jSExecutionScope, long j) {
        AnonymousClass066.A04(AnonymousClass001.A1S(jSExecutionScope));
        LocalJSRef.asJavaObject(jSExecutionScope, j, InterfaceC44100Kr6.class);
        throw AnonymousClass001.A0R("getPropertyNames");
    }
}
