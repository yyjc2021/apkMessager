package p000X;

import android.widget.Chronometer;

/* loaded from: classes5.dex */
public final class A8N implements Chronometer.OnChronometerTickListener {
    public static final A8N A00 = new A8N();

    @Override // android.widget.Chronometer.OnChronometerTickListener
    public final void onChronometerTick(Chronometer chronometer) {
        CharSequence text = chronometer.getText();
        int length = text.length();
        if (length <= 0 || text.charAt(0) != '0') {
            return;
        }
        chronometer.setText(text.subSequence(1, length));
    }
}
