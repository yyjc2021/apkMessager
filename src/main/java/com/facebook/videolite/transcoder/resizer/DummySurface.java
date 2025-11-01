package com.facebook.videolite.transcoder.resizer;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.Surface;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.HandlerThreadC51368Oro;
import p000X.QSX;

/* loaded from: classes10.dex */
public final class DummySurface extends Surface {
    public static QSX A02;
    public boolean A00;
    public final HandlerThreadC51368Oro A01;

    public DummySurface(SurfaceTexture surfaceTexture, HandlerThreadC51368Oro handlerThreadC51368Oro) {
        super(surfaceTexture);
        this.A01 = handlerThreadC51368Oro;
    }

    @Override // android.view.Surface
    public void release() {
        super.release();
        HandlerThreadC51368Oro handlerThreadC51368Oro = this.A01;
        synchronized (handlerThreadC51368Oro) {
            if (!this.A00) {
                Handler handler = handlerThreadC51368Oro.A00;
                if (handler == null) {
                    C24750yX.A0O("handler");
                    throw C0RU.createAndThrow();
                }
                handler.sendEmptyMessage(2);
                this.A00 = true;
            }
        }
    }
}
