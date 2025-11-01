package com.facebook.common.fury.reliability.sapienz;

import com.facebook.fury.context.ReqContext;
import com.facebook.fury.props.Prop;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass001;
import p000X.C23670vf;
import p000X.C23760vs;
import p000X.C4MK;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class CustomEventSerializer extends StdSerializer {
    public CustomEventSerializer() {
        super(C23670vf.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws IOException {
        C23670vf c23670vf = (C23670vf) obj;
        c4mk.A0m();
        int i = c23670vf.A00;
        c4mk.A16("reason");
        c4mk.A0q(i);
        String str = c23670vf.A05;
        if (str != null) {
            c4mk.A16("threadName");
            c4mk.A1A(str);
        }
        long j = c23670vf.A02;
        c4mk.A16("threadId");
        c4mk.A0u(j);
        long j2 = c23670vf.A03;
        c4mk.A16("time");
        c4mk.A0u(j2);
        int i2 = c23670vf.A01;
        c4mk.A16("type");
        c4mk.A0q(i2);
        Object obj2 = c23670vf.A06;
        if (obj2 != null) {
            c4mk.A16("throwable");
            c4mk.A0X(obj2);
        }
        ReqContext reqContext = c23670vf.A04;
        long currentTid = reqContext.getCurrentTid();
        int currentSeqId = reqContext.getCurrentSeqId();
        long parentTid = reqContext.getParentTid();
        int parentSeqId = reqContext.getParentSeqId();
        String tag = reqContext.getTag();
        int type = reqContext.getType();
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itGlobalProps = reqContext.globalProps();
        while (itGlobalProps.hasNext()) {
            Prop prop = (Prop) itGlobalProps.next();
            mapA0w.put(Integer.valueOf(prop.key()), prop.value());
        }
        HashMap mapA0w2 = AnonymousClass001.A0w();
        Iterator itLocalProps = reqContext.localProps();
        while (itLocalProps.hasNext()) {
            Prop prop2 = (Prop) itLocalProps.next();
            mapA0w2.put(Integer.valueOf(prop2.key()), prop2.value());
        }
        C23760vs c23760vs = new C23760vs();
        c23760vs.A03 = currentTid;
        c23760vs.A00 = currentSeqId;
        c23760vs.A04 = parentTid;
        c23760vs.A01 = parentSeqId;
        c23760vs.A05 = tag;
        c23760vs.A02 = type;
        c23760vs.A06 = mapA0w;
        c23760vs.A07 = mapA0w2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4mk.A16("reqContext");
        c4mk.A0X(c23760vs);
        c4mk.A0j();
    }
}
