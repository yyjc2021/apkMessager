package p000X;

import androidx.compose.runtime.MutableState;
import com.meta.compose.material3.bottomsheet.AnchoredDraggableState;

/* loaded from: classes8.dex */
public interface L0E extends MutableState, U7V {
    static float A00(AnchoredDraggableState anchoredDraggableState) {
        if (Float.isNaN(anchoredDraggableState.A02.Ap9())) {
            return 0.0f;
        }
        return anchoredDraggableState.A02.Ap9();
    }

    float Ap9();

    void Cz8(float f);
}
