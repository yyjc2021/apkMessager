package p000X;

import android.app.Person;
import androidx.core.graphics.drawable.IconCompat;

/* renamed from: X.5vy */
/* loaded from: classes4.dex */
public abstract class AbstractC125775vy {
    public static Person A00(C125715vs c125715vs) {
        Person.Builder name = new Person.Builder().setName(c125715vs.A01);
        IconCompat iconCompat = c125715vs.A00;
        return name.setIcon(iconCompat != null ? AbstractC122055ou.A00(null, iconCompat) : null).setUri(c125715vs.A03).setKey(c125715vs.A02).setBot(c125715vs.A04).setImportant(c125715vs.A05).build();
    }

    public static C125715vs A01(Person person) {
        return new C125715vs(person.getIcon() != null ? AbstractC122055ou.A01(person.getIcon()) : null, person.getName(), person.getKey(), person.getUri(), person.isBot(), person.isImportant());
    }
}
