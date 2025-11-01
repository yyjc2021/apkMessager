package p000X;

import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public abstract class Mjf {
    public static final List A00;

    static {
        C49839O0r c49839O0rA00 = C49839O0r.A00("findfriends/browse.*");
        C49839O0r c49839O0rA002 = C49839O0r.A00("friends/center.*");
        C49839O0r c49839O0rA003 = C49839O0r.A00("home.php.*");
        C49839O0r c49839O0rA004 = C49839O0r.A00("profile.php.*");
        C49839O0r c49839O0rA005 = C49839O0r.A00("about/graphsearch.*");
        M26 m26 = new M26();
        ((C49839O0r) m26).A00 = Pattern.compile("^(https|http)://m.(.*\\.)?facebook.com/.*");
        m26.A00 = "map";
        A00 = AbstractC29301Ir.A03(c49839O0rA00, c49839O0rA002, c49839O0rA003, c49839O0rA004, c49839O0rA005, m26, C49839O0r.A00("events/\\d+.*"), C49839O0r.A00("saved/.*"), C49839O0r.A00("profile/edit/questions/.*"), C49839O0r.A00("appcenter.*"), C49839O0r.A00("travel/slideshow.*"));
    }
}
