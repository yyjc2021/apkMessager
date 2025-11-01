package com.facebook.tigon.iface;

import java.util.Map;
import p000X.C61262qA;
import p000X.C61302qF;
import p000X.EnumC61312qG;
import p000X.EnumC61472qa;

/* loaded from: classes3.dex */
public interface TigonRequest {
    public static final Companion Companion = Companion.A00;
    public static final String GET = "GET";
    public static final String HEAD = "HEAD";
    public static final String POST = "POST";

    public final class Companion {
        public static final /* synthetic */ Companion A00 = new Companion();
        public static final String GET = "GET";
        public static final String HEAD = "HEAD";
        public static final String POST = "POST";
    }

    long addedToMiddlewareSinceEpochMS();

    TigonAuthHandler authHandler();

    long connectionTimeoutMS();

    Object getLayerInformation(C61302qF c61302qF);

    Map headers();

    C61262qA httpPriority();

    HttpPriorityContext httpPriorityContext();

    long idleTimeoutMS();

    String loggingId();

    String method();

    EnumC61312qG purpose();

    boolean replaySafe();

    EnumC61472qa requestCategory();

    long requestTimeoutMS();

    boolean retryable();

    int startupStatusOnAdded();

    String url();
}
