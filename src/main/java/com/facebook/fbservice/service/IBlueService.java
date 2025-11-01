package com.facebook.fbservice.service;

import android.os.Bundle;
import android.os.IInterface;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.http.interfaces.RequestPriority;

/* loaded from: classes3.dex */
public interface IBlueService extends IInterface {
    boolean ADw(String str);

    boolean AEZ(RequestPriority requestPriority, String str);

    boolean CmD(ICompletionHandler iCompletionHandler, String str);

    String DCV(Bundle bundle, ViewerContext viewerContext, CallerContext callerContext, String str, boolean z);

    String DCW(Bundle bundle, ViewerContext viewerContext, CallerContext callerContext, ICompletionHandler iCompletionHandler, String str, boolean z, boolean z2);
}
