package com.facebook.java2js;

import com.facebook.systrace.Systrace;
import com.facebook.systrace.SystraceMessage;
import java.util.Stack;
import p000X.AbstractC24680yQ;
import p000X.AnonymousClass066;
import p000X.C0CT;
import p000X.C43279Kc9;
import p000X.J1U;
import p000X.J35;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class JSExecutionScope implements AutoCloseable {
    public static final ThreadLocal sThreadScopes = new C43279Kc9();
    public JSContext jsContext;
    public long jsToJavaCallsCountOnFirstEnter;
    public JSMemoryArena memoryArena;

    @Override // java.lang.AutoCloseable
    public void close() {
        Stack stack = (Stack) sThreadScopes.get();
        J35 j35 = (J35) stack.peek();
        int i = j35.A00 - 1;
        j35.A00 = i;
        if (i == 0) {
            stack.pop();
        }
        JSExecutionScope jSExecutionScope = stack.empty() ? null : ((J35) stack.peek()).A01;
        if (jSExecutionScope != this) {
            this.jsContext.setScope(jSExecutionScope);
        }
        if (jSExecutionScope == null) {
            this.jsContext.unlockWrapper();
            if (Systrace.A0F(536870912L)) {
                AbstractC24680yQ abstractC24680yQA00 = SystraceMessage.A00(SystraceMessage.A01, "", 536870912L);
                abstractC24680yQA00.A03("javaToJSCallsCount", 0L);
                abstractC24680yQA00.A03("jsToJavaCallsCount", J1U.A00 - this.jsToJavaCallsCountOnFirstEnter);
                abstractC24680yQA00.A00();
            }
        }
    }

    public JSExecutionScope enter() {
        J35 j35;
        AnonymousClass066.A00(this.jsContext);
        ThreadLocal threadLocal = sThreadScopes;
        if (((Stack) threadLocal.get()).empty()) {
            if (Systrace.A0F(536870912L)) {
                C0CT.A01(536870912L, "JSContext::lock", -1550189029);
                this.jsToJavaCallsCountOnFirstEnter = J1U.A00;
            }
            this.jsContext.lockWrapper();
        }
        Stack stack = (Stack) threadLocal.get();
        if (stack.empty() || (j35 = (J35) stack.peek()) == null || j35.A01 != this) {
            J35 j352 = new J35();
            j352.A01 = this;
            j352.A00 = 1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            stack.push(j352);
        } else {
            j35.A00++;
        }
        this.jsContext.setScope(this);
        return this;
    }
}
