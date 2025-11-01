package org.chromium.support_lib_boundary;

import android.content.Context;
import android.webkit.WebView;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import p000X.AbstractC36436HSr;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;

/* loaded from: classes8.dex */
public interface WebViewBuilderBoundaryInterface {

    /* loaded from: classes9.dex */
    public class Config implements Consumer {
        public int baseline = 0;
        public List A01 = AnonymousClass001.A0t();
        public List A00 = AnonymousClass001.A0t();
        public List A02 = AnonymousClass001.A0t();

        @Override // java.util.function.Consumer
        public void accept(BiConsumer biConsumer) {
            biConsumer.accept(AbstractC93734aB.A10(), Integer.valueOf(this.baseline));
            biConsumer.accept(AbstractC36436HSr.A0m(), new Object[]{this.A01, this.A00, this.A02});
        }

        public void addJavascriptInterface(Object obj, String str, List list) {
            this.A01.add(obj);
            this.A00.add(str);
            this.A02.add(list);
        }
    }

    WebView build(Context context, Consumer consumer);
}
