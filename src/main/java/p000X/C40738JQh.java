package p000X;

import android.content.Context;
import android.graphics.Typeface;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* renamed from: X.JQh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40738JQh {
    public Integer A00;
    public String A01;

    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C40738JQh(Context context, Typeface typeface) {
        int weight;
        int i;
        String str;
        int iValueOf = 400;
        if (typeface == Typeface.DEFAULT || typeface == Typeface.SANS_SERIF || typeface == C43911wQ.A01(context, C0RG.A01)) {
            this.A01 = "Roboto";
        } else {
            if (typeface == Typeface.DEFAULT_BOLD || typeface == C43911wQ.A01(context, C0RG.A0N)) {
                this.A01 = "Roboto";
                i = 700;
            } else if (typeface == C43911wQ.A01(context, C0RG.A0C)) {
                this.A01 = "Roboto";
                i = 500;
            } else if (typeface == C43911wQ.A01(context, C0RG.A00)) {
                this.A01 = "Roboto";
                i = MapboxConstants.ANIMATION_DURATION;
            } else {
                if (typeface != Typeface.MONOSPACE) {
                    str = typeface == Typeface.SERIF ? "serif" : "monospace";
                    if (this.A01 == null) {
                        this.A01 = "Roboto";
                    }
                    weight = typeface.getWeight();
                    int iRound = 100;
                    if (weight >= 100) {
                        iRound = 900;
                        if (weight <= 900) {
                            iRound = Math.round(weight / 100.0f) * 100;
                        }
                    }
                    this.A00 = Integer.valueOf(iRound);
                }
                this.A01 = str;
            }
            iValueOf = Integer.valueOf(i);
        }
        this.A00 = iValueOf;
        if (this.A01 == null) {
        }
        weight = typeface.getWeight();
        int iRound2 = 100;
        if (weight >= 100) {
        }
        this.A00 = Integer.valueOf(iRound2);
    }
}
