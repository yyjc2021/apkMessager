package com.facebook.tigon.iface;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC61222q5;
import p000X.AnonymousClass001;
import p000X.C05A;
import p000X.C24750yX;
import p000X.C61262qA;
import p000X.C61302qF;
import p000X.EnumC61312qG;
import p000X.EnumC61472qa;

/* loaded from: classes2.dex */
public final class TigonRequestBuilder {
    public static final Companion Companion = new Companion();
    public long addedToMiddlewareSinceEpochMS;
    public TigonAuthHandler authHandler;
    public long connectionTimeoutMS;
    public final Map headers;
    public C61262qA httpPriority;
    public HttpPriorityContext httpPriorityContext;
    public long idleTimeoutMS;
    public Map layerInformation;
    public String loggingId;
    public final String method;
    public EnumC61312qG purpose;
    public boolean replaySafe;
    public EnumC61472qa requestCategory;
    public long requestTimeoutMS;
    public boolean retryable;
    public int startupStatusOnAdded;
    public final String url;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TigonRequestBuilder(TigonRequest tigonRequest) {
        this(tigonRequest.method(), tigonRequest.url(), C05A.A04(tigonRequest.headers()), tigonRequest.httpPriority(), tigonRequest.retryable(), tigonRequest.replaySafe(), new LinkedHashMap(), tigonRequest.connectionTimeoutMS(), tigonRequest.idleTimeoutMS(), tigonRequest.requestTimeoutMS(), tigonRequest.requestCategory(), tigonRequest.purpose(), tigonRequest.loggingId(), tigonRequest.startupStatusOnAdded(), tigonRequest.addedToMiddlewareSinceEpochMS(), tigonRequest.authHandler(), tigonRequest.httpPriorityContext());
        C24750yX.A0G(tigonRequest, 1);
        C61302qF[] c61302qFArr = AbstractC61222q5.A0A;
        this.layerInformation = new HashMap(10);
        int i = 0;
        do {
            C61302qF c61302qF = c61302qFArr[i];
            Object layerInformation = tigonRequest.getLayerInformation(c61302qF);
            if (layerInformation != null) {
                this.layerInformation.put(c61302qF, layerInformation);
            }
            i++;
        } while (i < 10);
    }

    public static final TigonRequest create(String str, String str2, String[] strArr, boolean z, FacebookLoggingRequestInfo facebookLoggingRequestInfo) {
        return Companion.create(str, str2, strArr, z, facebookLoggingRequestInfo);
    }

    public final TigonRequestBuilder addHeader(String str, String str2) {
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            this.headers.put(str, str2);
        }
        return this;
    }

    public final TigonRequestBuilder addHeaders(Map map) {
        C24750yX.A0G(map, 0);
        for (Map.Entry entry : map.entrySet()) {
            addHeader((String) entry.getKey(), (String) entry.getValue());
        }
        return this;
    }

    public final TigonRequestBuilder addLayerInformation(C61302qF c61302qF, Object obj) {
        C24750yX.A0G(c61302qF, 0);
        if (obj != null) {
            this.layerInformation.put(c61302qF, obj);
        }
        return this;
    }

    public final TigonRequest build() {
        return new TigonRequestImpl(this);
    }

    public final TigonRequestBuilder setAddedToMiddlewareSinceEpochMS(long j) {
        this.addedToMiddlewareSinceEpochMS = j;
        return this;
    }

    public final TigonRequestBuilder setAuthHandler(TigonAuthHandler tigonAuthHandler) {
        this.authHandler = tigonAuthHandler;
        return this;
    }

    public final TigonRequestBuilder setConnectionTimeoutMS(long j) {
        if (j < 0) {
            throw AnonymousClass001.A0L("ConnectionTimeout should be nonzero.");
        }
        this.connectionTimeoutMS = j;
        return this;
    }

    public final TigonRequestBuilder setHttpPriority(C61262qA c61262qA) {
        C24750yX.A0G(c61262qA, 0);
        this.httpPriority = c61262qA;
        return this;
    }

    public final TigonRequestBuilder setHttpPriorityContext(HttpPriorityContext httpPriorityContext) {
        this.httpPriorityContext = httpPriorityContext;
        return this;
    }

    public final TigonRequestBuilder setIdleTimeoutMS(long j) {
        if (j < 0) {
            throw AnonymousClass001.A0L("IdleTimeout should be nonzero.");
        }
        this.idleTimeoutMS = j;
        return this;
    }

    public final TigonRequestBuilder setLoggingId(String str) {
        C24750yX.A0G(str, 0);
        this.loggingId = str;
        return this;
    }

    public final TigonRequestBuilder setPurpose(EnumC61312qG enumC61312qG) {
        C24750yX.A0G(enumC61312qG, 0);
        this.purpose = enumC61312qG;
        return this;
    }

    public final TigonRequestBuilder setReplaySafe(boolean z) {
        this.replaySafe = z;
        return this;
    }

    public final TigonRequestBuilder setRequestCategory(EnumC61472qa enumC61472qa) {
        C24750yX.A0G(enumC61472qa, 0);
        this.requestCategory = enumC61472qa;
        return this;
    }

    public final TigonRequestBuilder setRequestTimeoutMS(long j) {
        if (j < 0) {
            throw AnonymousClass001.A0L("RequestTimeout should be nonzero.");
        }
        this.requestTimeoutMS = j;
        return this;
    }

    public final TigonRequestBuilder setRetryable(boolean z) {
        this.retryable = z;
        return this;
    }

    public final TigonRequestBuilder setStartupStatusOnAdded(int i) {
        this.startupStatusOnAdded = i;
        return this;
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final TigonRequest create(String str, String str2, String[] strArr, boolean z, FacebookLoggingRequestInfo facebookLoggingRequestInfo) {
            TigonRequestBuilder tigonRequestBuilder = new TigonRequestBuilder(str, str2);
            tigonRequestBuilder.retryable = z;
            int length = strArr.length;
            if ((length & 1) != 0) {
                throw AnonymousClass001.A0L("must have even number of flattened headers");
            }
            for (int i = 0; i < length; i += 2) {
                tigonRequestBuilder.addHeader(strArr[i], strArr[i + 1]);
            }
            if (facebookLoggingRequestInfo != null) {
                tigonRequestBuilder.addLayerInformation(AbstractC61222q5.A01, facebookLoggingRequestInfo);
            }
            return new TigonRequestImpl(tigonRequestBuilder);
        }

        public Companion() {
        }
    }

    public TigonRequestBuilder(String str, String str2, Map map, C61262qA c61262qA, boolean z, boolean z2, Map map2, long j, long j2, long j3, EnumC61472qa enumC61472qa, EnumC61312qG enumC61312qG, String str3, int i, long j4, TigonAuthHandler tigonAuthHandler, HttpPriorityContext httpPriorityContext) {
        this.method = str;
        this.url = str2;
        this.headers = map;
        this.httpPriority = c61262qA;
        this.retryable = z;
        this.replaySafe = z2;
        this.layerInformation = map2;
        this.connectionTimeoutMS = j;
        this.idleTimeoutMS = j2;
        this.requestTimeoutMS = j3;
        this.requestCategory = enumC61472qa;
        this.purpose = enumC61312qG;
        this.loggingId = str3;
        this.startupStatusOnAdded = i;
        this.addedToMiddlewareSinceEpochMS = j4;
        this.authHandler = tigonAuthHandler;
        this.httpPriorityContext = httpPriorityContext;
    }

    public final class TigonRequestImpl implements TigonRequest {
        public final long addedToMiddlewareSinceEpochMS;
        public final TigonAuthHandler authHandler;
        public final long connectionTimeoutMS;
        public final Map headers;
        public final C61262qA httpPriority;
        public final HttpPriorityContext httpPriorityContext;
        public final long idleTimeoutMS;
        public final Map layerInformation;
        public final String loggingId;
        public final String method;
        public final EnumC61312qG purpose;
        public final boolean replaySafe;
        public final EnumC61472qa requestCategory;
        public final long requestTimeoutMS;
        public final boolean retryable;
        public final int startupStatusOnAdded;
        public final String url;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public TigonRequestImpl(TigonRequestBuilder tigonRequestBuilder) {
            this(tigonRequestBuilder.method, tigonRequestBuilder.url, C05A.A0A(tigonRequestBuilder.headers), tigonRequestBuilder.httpPriority, tigonRequestBuilder.retryable, tigonRequestBuilder.replaySafe, C05A.A0A(tigonRequestBuilder.layerInformation), tigonRequestBuilder.requestCategory, tigonRequestBuilder.purpose, tigonRequestBuilder.connectionTimeoutMS, tigonRequestBuilder.idleTimeoutMS, tigonRequestBuilder.requestTimeoutMS, tigonRequestBuilder.loggingId, tigonRequestBuilder.startupStatusOnAdded, tigonRequestBuilder.addedToMiddlewareSinceEpochMS, tigonRequestBuilder.authHandler, tigonRequestBuilder.httpPriorityContext);
            C24750yX.A0G(tigonRequestBuilder, 1);
        }

        @Override // com.facebook.tigon.iface.TigonRequest
        public long addedToMiddlewareSinceEpochMS() {
            return this.addedToMiddlewareSinceEpochMS;
        }

        @Override // com.facebook.tigon.iface.TigonRequest
        public TigonAuthHandler authHandler() {
            return this.authHandler;
        }

        @Override // com.facebook.tigon.iface.TigonRequest
        public long connectionTimeoutMS() {
            return this.connectionTimeoutMS;
        }

        @Override // com.facebook.tigon.iface.TigonRequest
        public Object getLayerInformation(C61302qF c61302qF) {
            C24750yX.A0G(c61302qF, 0);
            return this.layerInformation.get(c61302qF);
        }

        @Override // com.facebook.tigon.iface.TigonRequest
        public Map headers() {
            return this.headers;
        }

        @Override // com.facebook.tigon.iface.TigonRequest
        public C61262qA httpPriority() {
            return this.httpPriority;
        }

        @Override // com.facebook.tigon.iface.TigonRequest
        public HttpPriorityContext httpPriorityContext() {
            return this.httpPriorityContext;
        }

        @Override // com.facebook.tigon.iface.TigonRequest
        public long idleTimeoutMS() {
            return this.idleTimeoutMS;
        }

        @Override // com.facebook.tigon.iface.TigonRequest
        public String loggingId() {
            return this.loggingId;
        }

        @Override // com.facebook.tigon.iface.TigonRequest
        public String method() {
            return this.method;
        }

        @Override // com.facebook.tigon.iface.TigonRequest
        public EnumC61312qG purpose() {
            return this.purpose;
        }

        @Override // com.facebook.tigon.iface.TigonRequest
        public boolean replaySafe() {
            return this.replaySafe;
        }

        @Override // com.facebook.tigon.iface.TigonRequest
        public EnumC61472qa requestCategory() {
            return this.requestCategory;
        }

        @Override // com.facebook.tigon.iface.TigonRequest
        public long requestTimeoutMS() {
            return this.requestTimeoutMS;
        }

        @Override // com.facebook.tigon.iface.TigonRequest
        public boolean retryable() {
            return this.retryable;
        }

        @Override // com.facebook.tigon.iface.TigonRequest
        public int startupStatusOnAdded() {
            return this.startupStatusOnAdded;
        }

        @Override // com.facebook.tigon.iface.TigonRequest
        public String url() {
            return this.url;
        }

        public TigonRequestImpl(String str, String str2, Map map, C61262qA c61262qA, boolean z, boolean z2, Map map2, EnumC61472qa enumC61472qa, EnumC61312qG enumC61312qG, long j, long j2, long j3, String str3, int i, long j4, TigonAuthHandler tigonAuthHandler, HttpPriorityContext httpPriorityContext) {
            C24750yX.A0G(str, 1);
            C24750yX.A0G(str2, 2);
            C24750yX.A0G(map, 3);
            C24750yX.A0G(c61262qA, 4);
            C24750yX.A0G(map2, 7);
            C24750yX.A0G(enumC61472qa, 8);
            C24750yX.A0G(enumC61312qG, 9);
            C24750yX.A0G(str3, 13);
            this.method = str;
            this.url = str2;
            this.headers = map;
            this.httpPriority = c61262qA;
            this.retryable = z;
            this.replaySafe = z2;
            this.layerInformation = map2;
            this.requestCategory = enumC61472qa;
            this.purpose = enumC61312qG;
            this.connectionTimeoutMS = j;
            this.idleTimeoutMS = j2;
            this.requestTimeoutMS = j3;
            this.loggingId = str3;
            this.startupStatusOnAdded = i;
            this.addedToMiddlewareSinceEpochMS = j4;
            this.authHandler = tigonAuthHandler;
            this.httpPriorityContext = httpPriorityContext;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TigonRequestBuilder(String str, String str2) {
        this(str, str2, new LinkedHashMap(), new C61262qA((byte) 3, true), true, false, new LinkedHashMap(), 0L, 0L, 0L, EnumC61472qa.A0E, EnumC61312qG.A04, "", -1, -1L, null, null);
        C24750yX.A0G(str, 1);
        C24750yX.A0G(str2, 2);
    }
}
